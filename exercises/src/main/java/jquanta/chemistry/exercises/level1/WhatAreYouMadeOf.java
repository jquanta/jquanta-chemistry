package jquanta.chemistry.exercises.level1;

import jquanta.chemistry.elements.Element;
import jquanta.chemistry.formula.Compound;
import org.djunits.quantity.Mass;
import org.djunits.util.Constants;

/**
 * Solution of the exercise in exercises/docs/level-1/1_what_are_you_made_of.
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
        return body.scaleBy(part);
    }

    /** Step 2: how many atoms of this element there are in this mass. */
    static double atomsIn(Mass mass, Element element) {
        double moles = element.molarMass().amountIn(mass).si;
        return moles * Constants.AVOGADRO.si;
    }

    /** Step 3: how much of this element is left in your body, if you take out all the water. */
    static Mass withoutWater(Mass body, double part, Element element) {
        Mass water = massOf(body, WATER);
        double partOfWater = Compound.WATER.formula().massFraction(element);
        return massOf(body, part).subtract(water.scaleBy(partOfWater));
    }
}
