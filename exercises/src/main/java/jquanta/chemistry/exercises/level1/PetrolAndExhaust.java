package jquanta.chemistry.exercises.level1;

import jquanta.chemistry.reaction.Reaction;
import org.djunits.quantity.Mass;

/**
 * Exercise: 50 liters of petrol weighs about 37 kg. How can burning it produce more than 110 kg of carbon dioxide?
 *
 * The assignment is in exercises/docs/level-1/3_petrol_and_exhaust.
 */
public class PetrolAndExhaust {

    public static void main(String[] args) {
        Mass petrol = new Mass(37, Mass.Unit.kg);
        System.out.println("The balanced reaction is " + balancedBurning());
        System.out.println("Burning " + petrol + " of octane makes " + carbonDioxideFrom(petrol) + " of CO2");
    }

    public static Reaction balancedBurning() {
        return null; // TODO
    }

    public static Mass carbonDioxideFrom(Mass petrol) {
        return null; // TODO
    }
}
