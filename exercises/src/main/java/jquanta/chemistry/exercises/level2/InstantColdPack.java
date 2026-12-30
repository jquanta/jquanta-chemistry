package jquanta.chemistry.exercises.level2;

import jquanta.chemistry.formula.Formula;
import jquanta.chemistry.quantities.MolarEnergy;
import org.djunits.quantity.Mass;
import org.djunits.quantity.Temperature;
import org.djunits.quantity.TemperatureDifference;

/**
 * Exercise: which salt makes the best cold pack?
 *
 * The assignment is in exercises/docs/level-2/4_instant_cold_pack.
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
        // Your program starts here
    }

    static Mass grams(double number) {
        return new Mass(number, Mass.Unit.g);
    }
}
