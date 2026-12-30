package jquanta.chemistry.exercises.level2;

import jquanta.chemistry.formula.Formula;
import jquanta.chemistry.quantities.MolarEnergy;
import jquanta.chemistry.thermochemistry.Thermochemistry;
import org.djunits.quantity.AmountOfSubstance;
import org.djunits.quantity.Energy;
import org.djunits.quantity.Mass;
import org.djunits.quantity.Temperature;
import org.djunits.quantity.TemperatureDifference;

/**
 * Solution of the exercise in exercises/docs/level-2/4_instant_cold_pack.
 */
public class InstantColdPack {

    /**
     * Six white grains. For each of them: the formula, the heat of solution in kilojoules per mole, and how many grams can
     * dissolve in 100 g of water of 0 °C.
     */
    enum Salt {
        AMMONIUM_NITRATE("NH4NO3", 25.69, 118),
        UREA("CO(NH2)2", 15.33, 66.7),
        AMMONIUM_CHLORIDE("NH4Cl", 14.78, 29.4),
        POTASSIUM_CHLORIDE("KCl", 17.22, 28),
        TABLE_SALT("NaCl", 3.88, 35.65),
        CALCIUM_CHLORIDE("CaCl2", -81.3, 59.5);

        final Formula formula;
        final MolarEnergy heatOfSolution;
        final double gramsIn100;

        Salt(String formula, double kilojoulesPerMole, double gramsIn100) {
            this.formula = Formula.of(formula);
            this.heatOfSolution = MolarEnergy.ofKilojoulesPerMole(kilojoulesPerMole);
            this.gramsIn100 = gramsIn100;
        }
    }

    /** 250 mL of water. */
    static final Mass WATER = grams(250);
    static final TemperatureDifference COLDER = new TemperatureDifference(15, Temperature.Unit.degC);

    public static void main(String[] args) {
        System.out.println("Heat: " + heat(WATER, COLDER).getInUnit(Energy.Unit.kJ) + " kJ");
        for (Salt salt : Salt.values()) {
            Mass needed = needed(salt, WATER, COLDER);
            System.out.printf("%-19s %6.1f g needed, %5.0f g can dissolve, %6.1f degrees with 50 g in 250 mL%n", salt,
                    needed.getInUnit(Mass.Unit.g), canDissolve(salt, WATER).getInUnit(Mass.Unit.g),
                    warming(salt, grams(50), WATER));
        }
        System.out.println("30 g of ammonium nitrate in 100 mL: " + warming(Salt.AMMONIUM_NITRATE, grams(30), grams(100)));
        System.out.println("40 g of calcium chloride in 100 mL: " + warming(Salt.CALCIUM_CHLORIDE, grams(40), grams(100)));
        System.out.println("All the table salt that dissolves in 250 mL: "
                + warming(Salt.TABLE_SALT, canDissolve(Salt.TABLE_SALT, WATER), WATER));
    }

    /** Step 1: the heat that this water must lose. */
    static Energy heat(Mass water, TemperatureDifference colder) {
        return Thermochemistry.heatOfWater(water, colder);
    }

    /** Step 2: how much of this salt moves that much heat. */
    static Mass needed(Salt salt, Mass water, TemperatureDifference colder) {
        return Thermochemistry.massForHeat(heat(water, colder), salt.formula, salt.heatOfSolution);
    }

    /** Step 3: how many degrees warmer the water gets. Below zero: colder. */
    static double warming(Salt salt, Mass mass, Mass water) {
        AmountOfSubstance moles = salt.formula.molarMass().amountIn(mass);
        double taken = salt.heatOfSolution.multiply(moles).si;
        TemperatureDifference oneDegree = new TemperatureDifference(1, Temperature.Unit.degC);
        return -taken / Thermochemistry.heatOfWater(water, oneDegree).si;
    }

    /** Step 4: how much of this salt can dissolve in water that is almost freezing. */
    static Mass canDissolve(Salt salt, Mass water) {
        return water.scaleBy(salt.gramsIn100 / 100);
    }

    static Mass grams(double number) {
        return new Mass(number, Mass.Unit.g);
    }
}
