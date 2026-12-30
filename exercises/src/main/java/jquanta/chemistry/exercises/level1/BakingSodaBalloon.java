package jquanta.chemistry.exercises.level1;

import jquanta.chemistry.formula.Compound;
import jquanta.chemistry.gases.GasLaws;
import jquanta.chemistry.quantities.Concentration;
import jquanta.common.charts.SimpleChart;
import org.djunits.quantity.AmountOfSubstance;
import org.djunits.quantity.Mass;
import org.djunits.quantity.Pressure;
import org.djunits.quantity.Temperature;
import org.djunits.quantity.Volume;

/**
 * Solution of the exercise in exercises/docs/level-1/4_baking_soda_balloon.
 */
public class BakingSodaBalloon {

    static final Temperature ROOM = new Temperature(20, Temperature.Unit.degC);
    static final Pressure AIR = new Pressure(1, Pressure.Unit.atm);
    /** Kitchen vinegar with 5% acid. */
    static final Concentration VINEGAR = Concentration.ofMolesPerLiter(0.83);

    public static void main(String[] args) {
        Volume balloon = new Volume(1, Volume.Unit.L);
        System.out.println("Gas: " + gasIn(balloon));
        System.out.println("Baking soda: " + sodaFor(balloon).getInUnit(Mass.Unit.g) + " g");
        System.out.println("Vinegar: " + milliliters(vinegarFor(balloon)) + " mL");
        for (int grams : new int[] {1, 2, 3, 4, 5, 10}) {
            System.out.println(grams + " g gives " + milliliters(balloonFrom(grams(grams), milliliters(50))) + " mL");
        }
        System.out.println("20 mL of vinegar: " + milliliters(balloonFrom(grams(10), milliliters(20))) + " mL");
        System.out.println("10 g needs " + milliliters(VINEGAR.volumeFor(sodaMoles(grams(10)))) + " mL of vinegar");
        System.out.println("10 g and enough vinegar: " + milliliters(balloonFrom(grams(10), milliliters(1000))) + " mL");
        chart().show();
    }

    /** Step 1: how much gas there is in a balloon. */
    static AmountOfSubstance gasIn(Volume balloon) {
        return GasLaws.amount(AIR, balloon, ROOM);
    }

    /** Step 2: how much baking soda makes that gas. */
    static Mass sodaFor(Volume balloon) {
        return Compound.BAKING_SODA.molarMass().multiply(gasIn(balloon));
    }

    /** Step 2: how much vinegar makes that gas. */
    static Volume vinegarFor(Volume balloon) {
        return VINEGAR.volumeFor(gasIn(balloon));
    }

    /** Step 3: how big the balloon gets with this much baking soda and vinegar. */
    static Volume balloonFrom(Mass soda, Volume vinegar) {
        AmountOfSubstance fromSoda = sodaMoles(soda);
        AmountOfSubstance fromVinegar = VINEGAR.multiply(vinegar);
        AmountOfSubstance gas = fromSoda.lt(fromVinegar) ? fromSoda : fromVinegar;
        return GasLaws.volume(gas, AIR, ROOM);
    }

    static AmountOfSubstance sodaMoles(Mass soda) {
        return Compound.BAKING_SODA.molarMass().amountIn(soda);
    }

    /** Step 3: more and more baking soda, and always 50 mL of vinegar. */
    static SimpleChart chart() {
        SimpleChart chart = new SimpleChart("How big does the balloon get?");
        chart.setXAxis("Baking soda (g)");
        chart.setYAxis("Balloon (mL)");
        for (double grams = 0; grams <= 10; grams += 0.25) {
            chart.addPoint("50 mL of vinegar", grams, milliliters(balloonFrom(grams(grams), milliliters(50))));
        }
        return chart;
    }

    static Mass grams(double number) {
        return new Mass(number, Mass.Unit.g);
    }

    static Volume milliliters(double number) {
        return new Volume(number / 1000, Volume.Unit.L);
    }

    static double milliliters(Volume volume) {
        return volume.getInUnit(Volume.Unit.L) * 1000;
    }
}
