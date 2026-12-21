package jquanta.chemistry.exercises.level1;

import jquanta.chemistry.elements.Element;
import org.djunits.quantity.Density;
import org.djunits.quantity.Mass;
import org.djunits.quantity.Volume;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Checks the solutions of level 1.
 */
public class SolutionsTest {

    @Test
    public void testWhatAreYouMadeOf() {
        Mass you = new Mass(50, Mass.Unit.kg);
        assertEquals(32.5, WhatAreYouMadeOf.massOf(you, WhatAreYouMadeOf.OXYGEN_FRACTION).getInUnit(Mass.Unit.kg), 1e-9);
        assertEquals(9.0, WhatAreYouMadeOf.massOf(you, WhatAreYouMadeOf.CARBON_FRACTION).getInUnit(Mass.Unit.kg), 1e-9);
        assertTrue(WhatAreYouMadeOf.atomsIn(new Mass(12.011, Mass.Unit.g), Element.C) > 6.0e23);
        assertEquals(6.02214076e23, WhatAreYouMadeOf.atomsIn(new Mass(12.011, Mass.Unit.g), Element.C), 1e16);
    }

    @Test
    public void testSearchThePeriodicTable() {
        assertEquals(2, SearchThePeriodicTable.liquidsAtRoomTemperature().size());
        assertTrue(SearchThePeriodicTable.liquidsAtRoomTemperature().contains(Element.Hg));
        assertTrue(SearchThePeriodicTable.liquidsAtRoomTemperature().contains(Element.Br));
        assertEquals(Element.Os, SearchThePeriodicTable.densestMetal());
        assertEquals(22.59, SearchThePeriodicTable.densestMetal().density().getInUnit(Density.Unit.g_cm3), 1e-9);
        assertTrue(SearchThePeriodicTable.metalsThatFloatOnWater().contains(Element.Li));
        assertTrue(SearchThePeriodicTable.metalsThatFloatOnWater().contains(Element.Na));
        assertTrue(SearchThePeriodicTable.metalsThatFloatOnWater().contains(Element.K));
    }

    @Test
    public void testPetrolAndExhaust() {
        assertTrue(PetrolAndExhaust.balancedBurning().isBalanced());
        Mass exhaust = PetrolAndExhaust.carbonDioxideFrom(new Mass(37, Mass.Unit.kg));
        assertTrue(exhaust.getInUnit(Mass.Unit.kg) > 110);
        assertEquals(114, exhaust.getInUnit(Mass.Unit.kg), 1.5);
    }

    @Test
    public void testBakingSodaBalloon() {
        Volume balloon = new Volume(1, Volume.Unit.L);
        assertEquals(3.5, BakingSodaBalloon.bakingSodaFor(balloon).getInUnit(Mass.Unit.g), 0.2);
        assertEquals(0.050, BakingSodaBalloon.vinegarFor(balloon).getInUnit(Volume.Unit.L), 0.005);
    }
}
