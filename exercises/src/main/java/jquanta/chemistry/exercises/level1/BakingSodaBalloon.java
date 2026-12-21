package jquanta.chemistry.exercises.level1;

import org.djunits.quantity.Mass;
import org.djunits.quantity.Volume;

/**
 * Exercise: how many grams of baking soda and how much vinegar do you need to fill a 1-liter balloon?
 *
 * The assignment is in exercises/docs/level-1/4_baking_soda_balloon.
 */
public class BakingSodaBalloon {

    public static void main(String[] args) {
        Volume balloon = new Volume(1, Volume.Unit.L);
        System.out.println("Baking soda: " + bakingSodaFor(balloon));
        System.out.println("Vinegar: " + vinegarFor(balloon));
    }

    public static Mass bakingSodaFor(Volume balloon) {
        return null; // TODO
    }

    public static Volume vinegarFor(Volume balloon) {
        return null; // TODO
    }
}
