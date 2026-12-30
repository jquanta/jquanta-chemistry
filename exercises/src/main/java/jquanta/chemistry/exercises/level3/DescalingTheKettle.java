package jquanta.chemistry.exercises.level3;

import jquanta.chemistry.formula.Compound;
import jquanta.chemistry.formula.Formula;
import jquanta.chemistry.gases.GasLaws;
import jquanta.chemistry.quantities.Concentration;
import jquanta.chemistry.reaction.Reaction;
import jquanta.chemistry.stoichiometry.Stoichiometry;
import jquanta.common.charts.SimpleChart;
import org.djunits.quantity.AmountOfSubstance;
import org.djunits.quantity.Mass;
import org.djunits.quantity.Pressure;
import org.djunits.quantity.Temperature;
import org.djunits.quantity.Volume;

/**
 * Solution of the exercise in exercises/docs/level-3/2_descaling_the_kettle.
 */
public class DescalingTheKettle {

    /** The hardness of the water: how many moles of calcium there are in a liter, at most. */
    static final Concentration AMSTERDAM = Concentration.ofMolesPerLiter(0.00140);
    static final Concentration LONDON = Concentration.ofMolesPerLiter(0.00275);

    /** Clean the kettle when there is this much limescale in it. */
    static final Mass TOO_MUCH = new Mass(5, Mass.Unit.g);
    static final Volume LITER = new Volume(1, Volume.Unit.L);
    static final Volume A_DAY = new Volume(2, Volume.Unit.L);

    static final Concentration VINEGAR = Concentration.ofMolesPerLiter(0.83);
    static final Temperature ROOM = new Temperature(20, Temperature.Unit.degC);
    static final Pressure AIR = new Pressure(1, Pressure.Unit.atm);

    static final Formula CHALK = Compound.CHALK.formula();
    static final Formula CARBON_DIOXIDE = Compound.CARBON_DIOXIDE.formula();
    static final Formula CITRIC_ACID = Formula.of("C6H8O7");
    static final Formula CALCIUM_CITRATE = Formula.of("Ca3(C6H5O7)2");
    /** How many grams of calcium citrate dissolve in a liter. */
    static final double CITRATE_IN_A_LITER = 0.95;

    public static void main(String[] args) {
        System.out.println("Boiling: " + boiling());
        System.out.printf("Limescale from 1 liter: Amsterdam %.3f g, London %.3f g%n", grams(scaleFrom(LITER, AMSTERDAM)),
                grams(scaleFrom(LITER, LONDON)));
        System.out.printf("5 g after %.1f L in Amsterdam (%d days), %.1f L in London (%d days)%n", liters(waterFor(AMSTERDAM)),
                daysUntilTooMuch(AMSTERDAM), liters(waterFor(LONDON)), daysUntilTooMuch(LONDON));
        System.out.println("Vinegar: " + withVinegar());
        System.out.printf("%.0f mL of vinegar, %.2f L of gas%n", 1000 * liters(vinegarFor(TOO_MUCH)),
                liters(gasFrom(TOO_MUCH)));
        System.out.println("Citric acid: " + withCitricAcid());
        System.out.printf("%.1f g of citric acid, %.1f g of calcium citrate, and 1 liter dissolves %.2f g%n",
                grams(citricAcidFor(TOO_MUCH)), grams(citrateFrom(TOO_MUCH)), CITRATE_IN_A_LITER);
        System.out.printf("In a year: Amsterdam %.0f g, London %.0f g%n",
                grams(scaleFrom(A_DAY.scaleBy(365), AMSTERDAM)), grams(scaleFrom(A_DAY.scaleBy(365), LONDON)));
        chart().show();
    }

    /** Step 1: what happens when you heat hard water. */
    static Reaction boiling() {
        return Reaction.unbalanced("Ca(HCO3)2", "CaCO3 + H2O + CO2").balance();
    }

    /** Step 1: the most limescale that this water can leave. */
    static Mass scaleFrom(Volume water, Concentration hardness) {
        return CHALK.molarMass().multiply(hardness.multiply(water));
    }

    /** Step 2: how much water you boil until there is too much limescale. */
    static Volume waterFor(Concentration hardness) {
        return hardness.volumeFor(CHALK.molarMass().amountIn(TOO_MUCH));
    }

    /** Step 2: how many days it takes. */
    static int daysUntilTooMuch(Concentration hardness) {
        return (int) Math.ceil(waterFor(hardness).divide(A_DAY).si);
    }

    /** Step 3: vinegar and limescale. */
    static Reaction withVinegar() {
        return Reaction.unbalanced("CaCO3 + CH3COOH", "Ca(CH3COO)2 + H2O + CO2").balance();
    }

    /** Step 3: how much vinegar dissolves this limescale. 1 CaCO3 needs 2 CH3COOH. */
    static Volume vinegarFor(Mass scale) {
        return VINEGAR.volumeFor(CHALK.molarMass().amountIn(scale).scaleBy(2));
    }

    /** Step 3: how much gas comes out. */
    static Volume gasFrom(Mass scale) {
        AmountOfSubstance gas = Stoichiometry.molesOfProduct(withVinegar(), CHALK, CHALK.molarMass().amountIn(scale),
                CARBON_DIOXIDE);
        return GasLaws.volume(gas, AIR, ROOM);
    }

    /** Step 4: citric acid and limescale. */
    static Reaction withCitricAcid() {
        return Reaction.unbalanced("CaCO3 + C6H8O7", "Ca3(C6H5O7)2 + H2O + CO2").balance();
    }

    /** Step 4: how much citric acid dissolves this limescale. 3 CaCO3 need 2 C6H8O7. */
    static Mass citricAcidFor(Mass scale) {
        return CITRIC_ACID.molarMass().multiply(CHALK.molarMass().amountIn(scale).scaleBy(2.0 / 3));
    }

    /** Step 4: how much calcium citrate that makes. */
    static Mass citrateFrom(Mass scale) {
        return Stoichiometry.massOfProduct(withCitricAcid(), CHALK, scale, CALCIUM_CITRATE);
    }

    /** Step 2: the limescale in the kettle in 60 days, if you clean it as soon as there is too much. */
    static SimpleChart chart() {
        SimpleChart chart = new SimpleChart("How often do you clean the kettle?");
        chart.setXAxis("Day");
        chart.setYAxis("Limescale (g)");
        addKettle(chart, "Amsterdam", AMSTERDAM);
        addKettle(chart, "London", LONDON);
        return chart;
    }

    private static void addKettle(SimpleChart chart, String city, Concentration hardness) {
        Mass scale = Mass.ZERO;
        chart.addPoint(city, 0, 0);
        for (int day = 1; day <= 60; day++) {
            scale = scale.add(scaleFrom(A_DAY, hardness));
            chart.addPoint(city, day, grams(scale));
            if (scale.ge(TOO_MUCH)) {
                scale = Mass.ZERO;
                chart.addPoint(city, day, 0);
            }
        }
    }

    static double grams(Mass mass) {
        return mass.getInUnit(Mass.Unit.g);
    }

    static double liters(Volume volume) {
        return volume.getInUnit(Volume.Unit.L);
    }
}
