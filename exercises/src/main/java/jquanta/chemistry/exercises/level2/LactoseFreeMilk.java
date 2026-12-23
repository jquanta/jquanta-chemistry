package jquanta.chemistry.exercises.level2;

import jquanta.chemistry.formula.Formula;
import jquanta.chemistry.kinetics.EnzymeKinetics;
import jquanta.chemistry.quantities.Concentration;
import jquanta.chemistry.reaction.Reaction;
import jquanta.chemistry.stoichiometry.Stoichiometry;
import jquanta.common.charts.SimpleChart;
import org.djunits.quantity.AmountOfSubstance;
import org.djunits.quantity.CatalyticActivity;
import org.djunits.quantity.Density;
import org.djunits.quantity.Duration;
import org.djunits.quantity.Mass;
import org.djunits.quantity.Temperature;
import org.djunits.quantity.TemperatureDifference;
import org.djunits.quantity.Volume;

/**
 * Solution of the exercise in exercises/docs/level-2/5_lactose_free_milk.
 */
public class LactoseFreeMilk {

    /** Lactose, the sugar of milk: the same atoms as table sugar, in another order. */
    public static final Formula LACTOSE = Formula.of("C12H22O11");
    /** Glucose and galactose both have this formula. */
    public static final Formula GLUCOSE = Formula.of("C6H12O6");
    /** Lactase splits lactose into glucose and galactose. A water molecule joins in. */
    public static final Reaction SPLITTING = Reaction.parse("C12H22O11 + H2O -> 2 C6H12O6");

    /** One liter of milk. */
    public static final Volume MILK = new Volume(1, Volume.Unit.L);
    /** Milk is between 1.028 and 1.038 g/cm³ (Tetra Pak). */
    public static final Density MILK_DENSITY = new Density(1.03, Density.Unit.g_cm3);
    /** On average, 4.8% of milk is lactose (Tetra Pak). */
    public static final double LACTOSE_IN_MILK = 0.048;
    /** Lactose-free milk has less than 0.01% lactose, in many countries (Tetra Pak). */
    public static final double LACTOSE_FREE = 0.0001;
    /** Lactose-reduced milk has less than 1% lactose (Tetra Pak). */
    public static final double LACTOSE_REDUCED = 0.01;
    /** Km of the lactase of the yeast Kluyveromyces lactis: 12 to 17 mmol/L (Dickson, 1979). */
    public static final Concentration MICHAELIS_CONSTANT = Concentration.ofMolesPerLiter(0.015);
    /** Km of a lactase from the same yeast, sold to dairies, in whey at 45 °C: 80 mmol/L (Beltran, 2012). */
    public static final Concentration OTHER_MICHAELIS_CONSTANT = Concentration.ofMolesPerLiter(0.0801);

    /** The dairy in the study kept the milk with lactase in a cold tank for 24 hours. */
    public static final Duration IN_THE_TANK = new Duration(24, Duration.Unit.h);
    /** One step of the calculation. */
    public static final Duration STEP = new Duration(1, Duration.Unit.min);
    /** How much more enzyme we try each time in the search. */
    public static final CatalyticActivity A_BIT_MORE = new CatalyticActivity(0.01, CatalyticActivity.Unit.mukat);

    /** In the study: the seller's units of lactase per liter, in the fridge at 5 °C. */
    public static final double UNITS_IN_THE_FRIDGE = 9120;
    /** In the study: how long that took. */
    public static final Duration TIME_IN_THE_FRIDGE = new Duration(24, Duration.Unit.h);
    /** In the study: the seller's units of the same lactase per liter, at 20 °C. */
    public static final double UNITS_AT_ROOM_TEMPERATURE = 780;
    /** In the study: how long that took. */
    public static final Duration TIME_AT_ROOM_TEMPERATURE = new Duration(72, Duration.Unit.h);
    /** The temperature in the fridge, in the study. */
    public static final Temperature FRIDGE = new Temperature(5, Temperature.Unit.degC);
    /** Room temperature, in the study. */
    public static final Temperature ROOM = new Temperature(20, Temperature.Unit.degC);
    /** The step of the rule of thumb of van 't Hoff. */
    public static final TemperatureDifference TEN_DEGREES = new TemperatureDifference(10, Temperature.Unit.degC);

    public static void main(String[] args) {
        System.out.printf("Step 1: 1 liter of milk is %.0f g, with %.1f g of lactose (%.2f g/mol): %.3f mol.%n",
                grams(milkMass(MILK)), grams(lactoseMass(MILK)), LACTOSE.molarMass().gramsPerMole(),
                lactose(MILK).getInUnit(AmountOfSubstance.Unit.mol));

        Mass mostLeft = mostLactoseLeft(MILK, LACTOSE_FREE);
        System.out.printf("Step 2: lactose-free means at most %.3f g left, or %.2f mmol. Split %.2f%% of it.%n",
                grams(mostLeft), lactoseLeft(MILK, LACTOSE_FREE).getInUnit(AmountOfSubstance.Unit.mmol),
                100 * partToSplit(MILK, LACTOSE_FREE));

        CatalyticActivity fullSpeed = fullSpeedFor(MILK, IN_THE_TANK);
        System.out.printf("Step 3: done in 24 hours at full speed: %.2f µkat, that is %.0f µmol per minute.%n",
                microkatal(fullSpeed), fullSpeed.multiply(new Duration(1, Duration.Unit.min))
                        .getInUnit(AmountOfSubstance.Unit.mumol));

        Duration half = timeUntil(MILK, fullSpeed, lactose(MILK).scaleBy(0.5));
        Duration free = timeUntil(MILK, fullSpeed, lactoseLeft(MILK, LACTOSE_FREE));
        System.out.printf("Step 4: with %.2f µkat, half is split after %.1f h, lactose-free after %.1f h.%n",
                microkatal(fullSpeed), hours(half), hours(free));
        System.out.printf("        The rest after the first half takes %.1f h.%n", hours(free.subtract(half)));
        System.out.printf("        After 24 hours, %.1f g of lactose is still left.%n",
                grams(LACTOSE.molarMass().multiply(lactoseLeftAfter(MILK, fullSpeed, IN_THE_TANK))));
        System.out.printf("        Speed at the start: %.0f%% of full speed. At the end: %.0f%%.%n",
                100 * partOfFullSpeed(lactose(MILK)), 100 * partOfFullSpeed(lactoseLeft(MILK, LACTOSE_FREE)));

        CatalyticActivity enough = enoughEnzymeFor(MILK, IN_THE_TANK);
        System.out.printf("Step 5: lactose-free in 24 hours needs %.2f µkat, %.2f times as much.%n",
                microkatal(enough), enough.divide(fullSpeed).si());

        System.out.printf("Step 6: %,.0f U·h in the fridge, %,.0f U·h at room temperature.%n",
                UNITS_IN_THE_FRIDGE * hours(TIME_IN_THE_FRIDGE),
                UNITS_AT_ROOM_TEMPERATURE * hours(TIME_AT_ROOM_TEMPERATURE));
        System.out.printf("        At 20 °C, the lactase works %.1f times as fast as at 5 °C.%n",
                fasterAtRoomTemperature());
        System.out.printf("        That is %.1f times as fast for every 10 degrees warmer.%n", perTenDegrees());
        CatalyticActivity twice = enough.scaleBy(2);
        System.out.printf("        Twice the enzyme, %.2f µkat: lactose-free after %.1f h.%n",
                microkatal(twice), hours(timeUntil(MILK, twice, lactoseLeft(MILK, LACTOSE_FREE))));

        System.out.println();
        System.out.printf("Lactose-reduced with %.2f µkat: after %.1f h.%n", microkatal(fullSpeed),
                hours(timeUntil(MILK, fullSpeed, lactoseLeft(MILK, LACTOSE_REDUCED))));
        System.out.printf("With Km = 80 mmol/L and %.2f µkat: lactose-free after %.0f h. 24 hours needs %.2f µkat.%n",
                microkatal(enough), hours(timeUntil(MILK, enough, lactoseLeft(MILK, LACTOSE_FREE),
                        OTHER_MICHAELIS_CONSTANT)), microkatal(enoughEnzymeFor(MILK, IN_THE_TANK,
                        OTHER_MICHAELIS_CONSTANT)));
        Mass sugars = sugarsAfterSplitting(MILK);
        System.out.printf("Glucose and galactose: %.1f g together, %.1f g of each. %.1f g of water joined.%n",
                grams(sugars), grams(sugars) / 2, grams(sugars.subtract(lactoseMass(MILK))));
        CatalyticActivity label = asIfMicromolesPerMinute(UNITS_IN_THE_FRIDGE);
        System.out.printf("9120 U as if it were µmol per minute: %.0f µkat, %.0f times what the milk needs.%n",
                microkatal(label), label.divide(enough).si());

        drawChart(fullSpeed, enough);
    }

    /** How heavy this volume of milk is. */
    public static Mass milkMass(Volume milk) {
        return MILK_DENSITY.multiply(milk);
    }

    /** How many grams of lactose there are in this milk. */
    public static Mass lactoseMass(Volume milk) {
        return milkMass(milk).scaleBy(LACTOSE_IN_MILK);
    }

    /** How many moles of lactose there are in this milk. */
    public static AmountOfSubstance lactose(Volume milk) {
        return LACTOSE.molarMass().amountIn(lactoseMass(milk));
    }

    /** The most lactose that may be left, if at most this part of the milk may be lactose. */
    public static Mass mostLactoseLeft(Volume milk, double limit) {
        return milkMass(milk).scaleBy(limit);
    }

    /** The same, in moles. */
    public static AmountOfSubstance lactoseLeft(Volume milk, double limit) {
        return LACTOSE.molarMass().amountIn(mostLactoseLeft(milk, limit));
    }

    /** Which part of the lactose the enzyme must split, as a number from 0 to 1. */
    public static double partToSplit(Volume milk, double limit) {
        return 1 - mostLactoseLeft(milk, limit).divide(lactoseMass(milk)).si();
    }

    /** The activity that makes the milk lactose-free in this time, if the enzyme always worked at full speed. */
    public static CatalyticActivity fullSpeedFor(Volume milk, Duration time) {
        AmountOfSubstance toSplit = lactose(milk).subtract(lactoseLeft(milk, LACTOSE_FREE));
        return toSplit.divide(time);
    }

    /** The lactose left after one step: the enzyme works slower when there is less lactose. */
    public static AmountOfSubstance oneStep(AmountOfSubstance left, Volume milk, CatalyticActivity fullSpeed) {
        return oneStep(left, milk, fullSpeed, MICHAELIS_CONSTANT);
    }

    /** The same, for an enzyme with another Michaelis constant. */
    public static AmountOfSubstance oneStep(AmountOfSubstance left, Volume milk, CatalyticActivity fullSpeed,
            Concentration michaelisConstant) {
        Concentration lactose = Concentration.of(left, milk);
        CatalyticActivity speed = EnzymeKinetics.michaelisMenten(fullSpeed, lactose, michaelisConstant);
        AmountOfSubstance after = left.subtract(speed.multiply(STEP));
        return after.gt0() ? after : AmountOfSubstance.ZERO;
    }

    /** How fast the lactase works with this much lactose in the liter, as a part of its full speed. */
    public static double partOfFullSpeed(AmountOfSubstance left) {
        CatalyticActivity fullSpeed = new CatalyticActivity(1, CatalyticActivity.Unit.kat);
        Concentration lactose = Concentration.of(left, MILK);
        return EnzymeKinetics.michaelisMenten(fullSpeed, lactose, MICHAELIS_CONSTANT).divide(fullSpeed).si();
    }

    /** How much lactose is left after this time. */
    public static AmountOfSubstance lactoseLeftAfter(Volume milk, CatalyticActivity fullSpeed, Duration time) {
        AmountOfSubstance left = lactose(milk);
        for (Duration t = Duration.ZERO; t.lt(time); t = t.add(STEP)) {
            left = oneStep(left, milk, fullSpeed);
        }
        return left;
    }

    /** How long it takes until no more than this amount of lactose is left, one step at a time. */
    public static Duration timeUntil(Volume milk, CatalyticActivity fullSpeed, AmountOfSubstance end) {
        return timeUntil(milk, fullSpeed, end, MICHAELIS_CONSTANT);
    }

    /** The same, for an enzyme with another Michaelis constant. */
    public static Duration timeUntil(Volume milk, CatalyticActivity fullSpeed, AmountOfSubstance end,
            Concentration michaelisConstant) {
        AmountOfSubstance left = lactose(milk);
        Duration time = Duration.ZERO;
        while (left.gt(end)) {
            left = oneStep(left, milk, fullSpeed, michaelisConstant);
            time = time.add(STEP);
        }
        return time;
    }

    /** The smallest activity, in steps of 0.01 µkat, that makes the milk lactose-free in this time. */
    public static CatalyticActivity enoughEnzymeFor(Volume milk, Duration time) {
        return enoughEnzymeFor(milk, time, MICHAELIS_CONSTANT);
    }

    /** The same, for an enzyme with another Michaelis constant. */
    public static CatalyticActivity enoughEnzymeFor(Volume milk, Duration time, Concentration michaelisConstant) {
        AmountOfSubstance end = lactoseLeft(milk, LACTOSE_FREE);
        CatalyticActivity activity = fullSpeedFor(milk, time);
        while (timeUntil(milk, activity, end, michaelisConstant).gt(time)) {
            activity = activity.add(A_BIT_MORE);
        }
        return activity;
    }

    /**
     * How many times as fast the lactase works at 20 °C as at 5 °C. In the study, both doses made the milk
     * lactose-free.
     * Twice the enzyme does the same in half the time, so we compare the units times the hours.
     */
    public static double fasterAtRoomTemperature() {
        Duration inTheFridge = TIME_IN_THE_FRIDGE.scaleBy(UNITS_IN_THE_FRIDGE);
        Duration atRoomTemperature = TIME_AT_ROOM_TEMPERATURE.scaleBy(UNITS_AT_ROOM_TEMPERATURE);
        return inTheFridge.divide(atRoomTemperature).si();
    }

    /**
     * How many times as fast for every 10 degrees warmer: the rule of thumb of van 't Hoff,
     * Q10 = (R2 / R1) ^ (10 / ΔT).
     */
    public static double perTenDegrees() {
        double steps = ROOM.subtract(FRIDGE).divide(TEN_DEGREES).si();
        return Math.pow(fasterAtRoomTemperature(), 1 / steps);
    }

    /** How many grams of glucose and galactose together the lactose of this milk becomes. */
    public static Mass sugarsAfterSplitting(Volume milk) {
        return Stoichiometry.massOfProduct(SPLITTING, LACTOSE, lactoseMass(milk), GLUCOSE);
    }

    /** The activity, if these enzyme units were micromoles per minute: 1 U = 1 µmol/min. */
    public static CatalyticActivity asIfMicromolesPerMinute(double units) {
        return new AmountOfSubstance(units, AmountOfSubstance.Unit.mumol).divide(new Duration(1, Duration.Unit.min));
    }

    /** Draws the lactose left against the time, at full speed all the time and with Michaelis and Menten. */
    public static void drawChart(CatalyticActivity fullSpeed, CatalyticActivity enough) {
        SimpleChart chart = new SimpleChart("Lactose-free milk");
        chart.setXAxis("Time", Duration.Unit.h);
        chart.setYAxis("Lactose left in 1 liter", Mass.Unit.g);
        String straight = String.format("At full speed all the time, %.2f µkat", microkatal(fullSpeed));
        String slower = String.format("Michaelis-Menten, %.2f µkat", microkatal(fullSpeed));
        String faster = String.format("Michaelis-Menten, %.2f µkat", microkatal(enough));
        AmountOfSubstance leftStraight = lactose(MILK);
        AmountOfSubstance leftSlower = lactose(MILK);
        AmountOfSubstance leftFaster = lactose(MILK);
        for (int minute = 0; minute <= 48 * 60; minute++) {
            if (minute % 15 == 0) {
                Duration time = STEP.scaleBy(minute);
                chart.addPoint(straight, time, LACTOSE.molarMass().multiply(leftStraight));
                chart.addPoint(slower, time, LACTOSE.molarMass().multiply(leftSlower));
                chart.addPoint(faster, time, LACTOSE.molarMass().multiply(leftFaster));
            }
            AmountOfSubstance straightAfter = leftStraight.subtract(fullSpeed.multiply(STEP));
            leftStraight = straightAfter.gt0() ? straightAfter : AmountOfSubstance.ZERO;
            leftSlower = oneStep(leftSlower, MILK, fullSpeed);
            leftFaster = oneStep(leftFaster, MILK, enough);
        }
        chart.show();
    }

    private static double grams(Mass mass) {
        return mass.getInUnit(Mass.Unit.g);
    }

    private static double hours(Duration time) {
        return time.getInUnit(Duration.Unit.h);
    }

    private static double microkatal(CatalyticActivity activity) {
        return activity.getInUnit(CatalyticActivity.Unit.mukat);
    }
}
