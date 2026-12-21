package jquanta.chemistry.exercises.level1;

import jquanta.chemistry.formula.Formula;
import jquanta.chemistry.reaction.Reaction;
import jquanta.chemistry.stoichiometry.Stoichiometry;
import org.djunits.quantity.Mass;

/**
 * Solution of the exercise in exercises/docs/level-1/3_petrol_and_exhaust.
 */
public class PetrolAndExhaust {

    public static void main(String[] args) {
        Mass petrol = new Mass(37, Mass.Unit.kg);
        System.out.println(balancedBurning());
        System.out.println(carbonDioxideFrom(petrol));
    }

    public static Reaction balancedBurning() {
        return Reaction.unbalanced("C8H18 + O2", "CO2 + H2O").balance();
    }

    public static Mass carbonDioxideFrom(Mass petrol) {
        return Stoichiometry.massOfProduct(balancedBurning(), Formula.of("C8H18"), petrol, Formula.of("CO2"));
    }
}
