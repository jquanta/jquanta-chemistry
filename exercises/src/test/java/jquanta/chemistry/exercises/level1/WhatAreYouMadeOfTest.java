package jquanta.chemistry.exercises.level1;

import jquanta.chemistry.elements.Element;
import org.djunits.quantity.Mass;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

/**
 * Checks your methods in WhatAreYouMadeOf. The tests are switched off: remove the line with @Disabled to switch one on.
 */
public class WhatAreYouMadeOfTest {

    private static final Mass BODY = new Mass(40, Mass.Unit.kg);

    @Disabled("Step 1: remove this line")
    @Test
    public void testMassOf() {
        Mass carbon = WhatAreYouMadeOf.massOf(BODY, 0.18);
        Assertions.assertNotNull(carbon, "massOf still returns null");
        Assertions.assertEquals(7.2, carbon.getInUnit(Mass.Unit.kg), 0.001);
    }

    @Disabled("Step 2: remove this line")
    @Test
    public void testAtomsIn() {
        double atoms = WhatAreYouMadeOf.atomsIn(new Mass(12.011, Mass.Unit.g), Element.C);
        Assertions.assertEquals(6.022e23, atoms, 1e20, "12.011 grams of carbon is exactly one mole");
    }

    @Disabled("Step 3: remove this line")
    @Test
    public void testWithoutWater() {
        Mass carbon = WhatAreYouMadeOf.withoutWater(BODY, 0.18, Element.C);
        Assertions.assertNotNull(carbon, "withoutWater still returns null");
        Assertions.assertEquals(7.2, carbon.getInUnit(Mass.Unit.kg), 0.001, "There is no carbon in water");
        Mass oxygen = WhatAreYouMadeOf.withoutWater(BODY, 0.65, Element.O);
        Assertions.assertEquals(4.69, oxygen.getInUnit(Mass.Unit.kg), 0.01);
    }
}
