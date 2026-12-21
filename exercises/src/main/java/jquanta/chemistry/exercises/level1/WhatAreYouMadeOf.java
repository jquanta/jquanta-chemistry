package jquanta.chemistry.exercises.level1;

import jquanta.chemistry.elements.Element;
import org.djunits.quantity.Mass;

/**
 * Exercise: given your body weight, how many kilograms of carbon, oxygen and hydrogen are you, and how many atoms is that?
 *
 * The assignment is in exercises/docs/level-1/1_what_are_you_made_of. Every method below that says TODO is yours to finish.
 */
public class WhatAreYouMadeOf {

    /** A typical adult body is about 65% oxygen, 18% carbon and 10% hydrogen, by mass. */
    public static final double OXYGEN_FRACTION = 0.65;
    public static final double CARBON_FRACTION = 0.18;
    public static final double HYDROGEN_FRACTION = 0.10;

    public static void main(String[] args) {
        Mass you = new Mass(50, Mass.Unit.kg);

        System.out.println("You contain " + massOf(you, OXYGEN_FRACTION) + " of oxygen");
        System.out.println("You contain " + massOf(you, CARBON_FRACTION) + " of carbon");
        System.out.println("You contain " + massOf(you, HYDROGEN_FRACTION) + " of hydrogen");
        System.out.println("That is " + atomsIn(massOf(you, CARBON_FRACTION), Element.C) + " carbon atoms");
    }

    /** Step 1: the mass of one element in your body. */
    public static Mass massOf(Mass body, double fraction) {
        return null; // TODO
    }

    /** Step 2: how many atoms of this element sit in this mass. */
    public static double atomsIn(Mass mass, Element element) {
        return 0; // TODO
    }
}
