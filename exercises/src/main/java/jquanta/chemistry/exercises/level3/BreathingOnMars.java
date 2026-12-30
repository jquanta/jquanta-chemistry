package jquanta.chemistry.exercises.level3;

import jquanta.chemistry.electrochemistry.Electrochemistry;
import jquanta.chemistry.formula.Compound;
import jquanta.chemistry.formula.Formula;
import jquanta.chemistry.reaction.Reaction;
import jquanta.chemistry.stoichiometry.Stoichiometry;
import jquanta.common.charts.SimpleChart;
import org.djunits.quantity.AmountOfSubstance;
import org.djunits.quantity.Duration;
import org.djunits.quantity.ElectricPotential;
import org.djunits.quantity.Energy;
import org.djunits.quantity.Mass;
import org.djunits.quantity.Power;

/**
 * Solution of the exercise in exercises/docs/level-3/1_breathing_on_mars.
 */
public class BreathingOnMars {

    static final int ASTRONAUTS = 4;
    static final Mass OXYGEN_PER_PERSON = kilograms(0.84);
    static final ElectricPotential WATER_VOLTAGE = new ElectricPotential(1.23, ElectricPotential.Unit.V);
    static final Duration DAY = new Duration(24, Duration.Unit.h);

    /** The two machines, with the most oxygen they ever made, and the power they needed for it. */
    static final Machine SPACE_STATION = new Machine("Space station", new Power(3573, Power.Unit.W), kilograms(9.2));
    static final Machine MOXIE = new Machine("MOXIE", new Power(300, Power.Unit.W), kilograms(0.012 * 24));

    /** What one square meter of very good solar cells gives in a day, in kWh. */
    static final double CLEAR_DAY = 1.7;
    static final double DUST_STORM = 1.0;
    static final int STORM_DAYS = 60;

    /** A machine that makes oxygen: its power, and how much oxygen it makes in a day. */
    record Machine(String name, Power power, Mass perDay) {

        /** The energy for this much oxygen. */
        Energy energyFor(Mass oxygen) {
            return power.multiply(DAY).scaleBy(oxygen.divide(perDay).si);
        }
    }

    public static void main(String[] args) {
        System.out.println("Oxygen: " + oxygenPerDay());
        System.out.println("Water: " + waterFor(oxygenPerDay()));
        System.out.println("Hydrogen: " + waterFor(oxygenPerDay()).subtract(oxygenPerDay()));
        System.out.printf("At least: %.1f MJ, %.1f kWh%n", leastEnergyFor(oxygenPerDay()).getInUnit(Energy.Unit.MJ),
                kilowattHours(leastEnergyFor(oxygenPerDay())));
        for (Machine machine : new Machine[] {SPACE_STATION, MOXIE}) {
            double energy = kilowattHours(machine.energyFor(oxygenPerDay()));
            System.out.printf("%s: %.1f kWh for 1 kg, %.1f kWh a day, %.1f machines, %.1f m2, in a storm %.1f m2%n",
                    machine.name(), kilowattHours(machine.energyFor(kilograms(1))), energy,
                    oxygenPerDay().divide(machine.perDay()).si, energy / CLEAR_DAY, energy / DUST_STORM);
        }
        System.out.printf("Which part is not lost, space station: %.0f%%%n", 100
                * kilowattHours(leastEnergyFor(oxygenPerDay())) / kilowattHours(SPACE_STATION.energyFor(oxygenPerDay())));
        for (int area = 18; area <= 32; area += 2) {
            System.out.printf("%d m2 of solar cells: a tank of %.0f kg%n", area, tankFor(area).si);
        }
        System.out.printf("Days to fill the tank with 20 m2: %.0f%n", daysToFill(20));
        System.out.printf("Days to fill the tank with 24 m2: %.0f%n", daysToFill(24));
        System.out.println("Water back: " + waterBack());
        chart().show();
    }

    /** Step 1: how much oxygen they need in a day. */
    static Mass oxygenPerDay() {
        return OXYGEN_PER_PERSON.scaleBy(ASTRONAUTS);
    }

    /** Step 1: how much water you must split for this oxygen. 2 H2O make 1 O2. */
    static Mass waterFor(Mass oxygen) {
        return Compound.WATER.molarMass().multiply(Compound.OXYGEN.molarMass().amountIn(oxygen).scaleBy(2));
    }

    /** Step 2: the least energy that splits this water. Each O2 takes 4 electrons. */
    static Energy leastEnergyFor(Mass oxygen) {
        AmountOfSubstance electrons = Compound.OXYGEN.molarMass().amountIn(oxygen).scaleBy(4);
        return Electrochemistry.energyForElectrons(electrons, WATER_VOLTAGE);
    }

    /** Step 4: how much oxygen the machine of the space station makes in a day, with this many square meters. */
    static Mass madeWith(double squareMeters, double sunPerSquareMeter) {
        double energyForOneKilogram = kilowattHours(SPACE_STATION.energyFor(kilograms(1)));
        return kilograms(squareMeters * sunPerSquareMeter / energyForOneKilogram);
    }

    /** Step 5: the tank that you need for a storm of 60 days, with this many square meters. */
    static Mass tankFor(double squareMeters) {
        Mass missing = oxygenPerDay().subtract(madeWith(squareMeters, DUST_STORM));
        return missing.gt(Mass.ZERO) ? missing.scaleBy(STORM_DAYS) : Mass.ZERO;
    }

    /** Step 5: how many clear days it takes to fill that tank, with the oxygen that nobody breathes. */
    static double daysToFill(double squareMeters) {
        return tankFor(squareMeters).divide(madeWith(squareMeters, CLEAR_DAY).subtract(oxygenPerDay())).si;
    }

    /** Step 6: water that you get back, if all hydrogen reacts with the carbon dioxide of Mars. */
    static Mass waterBack() {
        Reaction sabatier = Reaction.unbalanced("CO2 + H2", "CH4 + H2O").balance();
        Mass hydrogen = waterFor(oxygenPerDay()).subtract(oxygenPerDay());
        return Stoichiometry.massOfProduct(sabatier, Formula.of("H2"), hydrogen, Formula.of("H2O"));
    }

    /** Step 5: the tank that you need, for more and more solar cells. */
    static SimpleChart chart() {
        SimpleChart chart = new SimpleChart("Solar cells or a bigger tank?");
        chart.setXAxis("Solar cells (m²)");
        chart.setYAxis("Oxygen in the tank (kg)");
        for (int area = 19; area <= 35; area++) {
            chart.addPoint("A storm of 60 days", area, tankFor(area).si);
        }
        return chart;
    }

    static Mass kilograms(double number) {
        return new Mass(number, Mass.Unit.kg);
    }

    static double kilowattHours(Energy energy) {
        return energy.getInUnit(Energy.Unit.kWh);
    }
}
