package jquanta.chemistry.exercises.level2;

import jquanta.chemistry.quantities.Concentration;
import org.djunits.quantity.Volume;

/**
 * Exercise: what does the pH do, if you add a base to an acid, drop by drop?
 *
 * The assignment is in exercises/docs/level-2/2_drop_by_drop.
 */
public class DropByDrop {

    static final Concentration ACID = Concentration.ofMolesPerLiter(0.10);
    static final Concentration BASE = Concentration.ofMolesPerLiter(0.10);
    static final Volume ACID_VOLUME = milliliters(25);

    public static void main(String[] args) {
        // Your program starts here
    }

    static Volume milliliters(double number) {
        return new Volume(number / 1000, Volume.Unit.L);
    }
}
