package jquanta.chemistry.exercises.level1;

import jquanta.chemistry.elements.Element;
import org.djunits.quantity.Mass;

/**
 * Exercise: which kind of atom do you have the most of?
 *
 * The assignment is in exercises/docs/level-1/1_what_are_you_made_of. Every method below that says TODO is yours to finish.
 */
public class WhatAreYouMadeOf {

    /** Which part of your weight is oxygen, carbon and hydrogen. The rest is nitrogen, calcium and a little of many others. */
    static final double OXYGEN = 0.65;
    static final double CARBON = 0.18;
    static final double HYDROGEN = 0.10;
    /** Which part of your weight is water. */
    static final double WATER = 0.60;

    public static void main(String[] args) {
        Mass you = new Mass(50, Mass.Unit.kg);

        System.out.println("Oxygen: " + massOf(you, OXYGEN));
        System.out.println("Carbon: " + massOf(you, CARBON));
        System.out.println("Hydrogen: " + massOf(you, HYDROGEN));

        System.out.println("Oxygen atoms: " + atomsIn(massOf(you, OXYGEN), Element.O));
        System.out.println("Carbon atoms: " + atomsIn(massOf(you, CARBON), Element.C));
        System.out.println("Hydrogen atoms: " + atomsIn(massOf(you, HYDROGEN), Element.H));

        System.out.println("Oxygen without the water: " + withoutWater(you, OXYGEN, Element.O));
        System.out.println("Carbon without the water: " + withoutWater(you, CARBON, Element.C));
        System.out.println("Hydrogen without the water: " + withoutWater(you, HYDROGEN, Element.H));
    }

    /** Step 1: how heavy one part of your body is. */
    static Mass massOf(Mass body, double part) {
        return null; // TODO
    }

    /** Step 2: how many atoms of this element there are in this mass. */
    static double atomsIn(Mass mass, Element element) {
        return 0; // TODO
    }

    /** Step 3: how much of this element is left in your body, if you take out all the water. */
    static Mass withoutWater(Mass body, double part, Element element) {
        return null; // TODO
    }
}
