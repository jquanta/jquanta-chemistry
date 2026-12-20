package vanthoff.exercises.level1;

import org.djunits.quantity.Mass;
import vanthoff.chemistry.formula.Formula;
import vanthoff.chemistry.reaction.Reaction;
import vanthoff.chemistry.stoichiometry.Stoichiometry;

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
