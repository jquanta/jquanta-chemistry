package jquanta.chemistry.exercises.level2;

import jquanta.chemistry.elements.Element;
import jquanta.chemistry.formula.Compound;

import java.util.List;
import java.util.Map;

/**
 * Exercise: a lab tells you which elements are in a white powder. Can you always tell what it is?
 *
 * The assignment is in exercises/docs/level-2/3_mystery_white_powder.
 */
public class MysteryWhitePowder {

    /** White powders that you can find in a kitchen or a school. */
    static final List<Compound> POWDERS = List.of(
            Compound.TABLE_SALT,
            Compound.SUGAR,
            Compound.of("grape sugar", "C6H12O6"),
            Compound.of("milk sugar", "C12H22O11"),
            Compound.BAKING_SODA,
            Compound.of("washing soda", "Na2CO3"),
            Compound.CHALK,
            Compound.of("citric acid", "C6H8O7"));

    static final List<Element> ELEMENTS =
            List.of(Element.H, Element.C, Element.O, Element.Na, Element.Cl, Element.Ca);

    /** What the lab found in each jar, in percent of the mass. An element that is not in the list, was not there. */
    static final Map<String, Map<Element, Double>> JARS = Map.of(
            "A", Map.of(Element.Na, 39.1, Element.Cl, 60.9),
            "B", Map.of(Element.Na, 27.6, Element.H, 1.1, Element.C, 14.1, Element.O, 57.2),
            "C", Map.of(Element.C, 39.8, Element.H, 6.8, Element.O, 53.4),
            "D", Map.of(Element.C, 42.3, Element.H, 6.4, Element.O, 51.3),
            "E", Map.of(Element.Na, 13.6, Element.H, 2.8, Element.C, 25.8, Element.O, 57.8));

    public static void main(String[] args) {
        // Your program starts here
    }
}
