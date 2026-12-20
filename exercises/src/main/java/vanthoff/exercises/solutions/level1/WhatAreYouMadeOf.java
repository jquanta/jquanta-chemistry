package vanthoff.exercises.solutions.level1;

import org.djunits.quantity.Mass;
import org.djunits.util.Constants;
import vanthoff.chemistry.elements.Element;
import vanthoff.chemistry.stoichiometry.Stoichiometry;

/** Solution: body composition from mass fractions, then atoms from moles. */
public class WhatAreYouMadeOf {

    public static final double OXYGEN_FRACTION = 0.65;
    public static final double CARBON_FRACTION = 0.18;
    public static final double HYDROGEN_FRACTION = 0.10;

    public static void main(String[] args) {
        Mass you = new Mass(50, Mass.Unit.kg);
        System.out.println("Oxygen: " + massOf(you, OXYGEN_FRACTION));
        System.out.println("Carbon: " + massOf(you, CARBON_FRACTION));
        System.out.println("Hydrogen: " + massOf(you, HYDROGEN_FRACTION));
        System.out.println("Carbon atoms: " + atomsIn(massOf(you, CARBON_FRACTION), Element.C));
    }

    public static Mass massOf(Mass body, double fraction) {
        return body.scaleBy(fraction);
    }

    public static double atomsIn(Mass mass, Element element) {
        return Stoichiometry.moles(mass, element.molarMass()).si * Constants.AVOGADRO.si;
    }
}
