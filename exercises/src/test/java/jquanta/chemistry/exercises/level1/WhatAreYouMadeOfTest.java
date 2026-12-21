package jquanta.chemistry.exercises.level1;

import jquanta.chemistry.elements.Element;
import org.djunits.quantity.Mass;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * Checks your methods in WhatAreYouMadeOf. On this branch, the tests are all switched on.
 */
public class WhatAreYouMadeOfTest {

    @Test
    public void testMassOf() {
        Mass oxygen = WhatAreYouMadeOf.massOf(new Mass(50, Mass.Unit.kg), 0.65);
        Assertions.assertNotNull(oxygen, "massOf still returns null");
        Assertions.assertEquals(32.5, oxygen.getInUnit(Mass.Unit.kg), 0.001);
    }

    @Test
    public void testAtomsIn() {
        double atoms = WhatAreYouMadeOf.atomsIn(new Mass(12.011, Mass.Unit.g), Element.C);
        Assertions.assertEquals(6.022e23, atoms, 1e20);
    }
}
