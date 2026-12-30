package jquanta.chemistry.exercises.level2;

import jquanta.chemistry.elements.Element;
import org.djunits.quantity.Mass;

import java.util.List;
import java.util.Map;

/**
 * Exercise: which metals make the best battery, and where does its energy come from?
 *
 * The assignment is in exercises/docs/level-2/1_the_better_lemon_battery.
 */
public class TheBetterLemonBattery {

    /** All metals that the library has a voltage for. */
    static final List<Element> METALS = List.of(Element.Li, Element.K, Element.Ca, Element.Na, Element.Mg, Element.Al,
            Element.Zn, Element.Fe, Element.Ni, Element.Sn, Element.Pb, Element.Cu, Element.Ag, Element.Au);

    /** How many electrons one atom gives away, for the metals that give them away easily. */
    static final Map<Element, Integer> ELECTRONS = Map.of(Element.Li, 1, Element.K, 1, Element.Ca, 2, Element.Na, 1,
            Element.Mg, 2, Element.Al, 3, Element.Zn, 2, Element.Fe, 2);

    static final Mass GRAM = new Mass(1, Mass.Unit.g);

    public static void main(String[] args) {
        // Your program starts here
    }
}
