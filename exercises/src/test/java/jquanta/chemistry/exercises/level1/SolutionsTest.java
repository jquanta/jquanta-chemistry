package jquanta.chemistry.exercises.level1;

import jquanta.chemistry.elements.Element;
import org.djunits.quantity.Density;
import org.djunits.quantity.Mass;
import org.djunits.quantity.Volume;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Checks the numbers on the pages of level 1.
 */
public class SolutionsTest {

    @Test
    public void testWhatAreYouMadeOf() {
        Mass you = new Mass(50, Mass.Unit.kg);
        Mass oxygen = WhatAreYouMadeOf.massOf(you, WhatAreYouMadeOf.OXYGEN);
        Mass carbon = WhatAreYouMadeOf.massOf(you, WhatAreYouMadeOf.CARBON);
        Mass hydrogen = WhatAreYouMadeOf.massOf(you, WhatAreYouMadeOf.HYDROGEN);
        assertEquals(32.5, kilograms(oxygen), 1e-9);
        assertEquals(9.0, kilograms(carbon), 1e-9);
        assertEquals(5.0, kilograms(hydrogen), 1e-9);
        assertEquals(1.22e27, WhatAreYouMadeOf.atomsIn(oxygen, Element.O), 0.01e27);
        assertEquals(4.5e26, WhatAreYouMadeOf.atomsIn(carbon, Element.C), 0.05e26);
        assertEquals(2.99e27, WhatAreYouMadeOf.atomsIn(hydrogen, Element.H), 0.01e27);
    }

    @Test
    public void testWithoutTheWater() {
        Mass you = new Mass(50, Mass.Unit.kg);
        assertEquals(5.9, kilograms(WhatAreYouMadeOf.withoutWater(you, WhatAreYouMadeOf.OXYGEN, Element.O)), 0.05);
        assertEquals(9.0, kilograms(WhatAreYouMadeOf.withoutWater(you, WhatAreYouMadeOf.CARBON, Element.C)), 1e-9);
        assertEquals(1.6, kilograms(WhatAreYouMadeOf.withoutWater(you, WhatAreYouMadeOf.HYDROGEN, Element.H)), 0.05);
    }

    @Test
    public void testSearchThePeriodicTable() {
        assertEquals(List.of(Element.Br, Element.Hg), liquidsAt(25));
        assertEquals(List.of(Element.Ga, Element.Br, Element.Cs, Element.Hg, Element.Fr), liquidsAt(30));
        assertEquals(List.of(Element.Ga, Element.Br, Element.Rb, Element.Cs, Element.Hg, Element.Fr), liquidsAt(40));
        assertEquals(List.of(Element.W, Element.Re), liquidsAt(5500));
        assertEquals(44, liquidsAt(2450).size());
        assertEquals(Element.Os, SearchThePeriodicTable.densestMetal());
        assertEquals(22.59, Element.Os.density().getInUnit(Density.Unit.g_cm3), 1e-9);
        assertEquals(22.56, Element.Ir.density().getInUnit(Density.Unit.g_cm3), 1e-9);
        assertEquals(List.of(Element.Li, Element.Na, Element.K), SearchThePeriodicTable.metalsThatFloatOnWater());
    }

    @Test
    public void testPetrolAndExhaust() {
        assertTrue(PetrolAndExhaust.burning().isBalanced());
        assertEquals(25, PetrolAndExhaust.burning().reactant(PetrolAndExhaust.OXYGEN).coefficient());
        Mass carbonDioxide = PetrolAndExhaust.made(PetrolAndExhaust.CARBON_DIOXIDE, PetrolAndExhaust.TANK);
        Mass water = PetrolAndExhaust.made(PetrolAndExhaust.WATER, PetrolAndExhaust.TANK);
        Mass oxygen = PetrolAndExhaust.oxygenFor(PetrolAndExhaust.TANK);
        assertEquals(114.0, kilograms(carbonDioxide), 0.05);
        assertEquals(52.5, kilograms(water), 0.05);
        assertEquals(129.6, kilograms(oxygen), 0.05);
        assertEquals(166.6, kilograms(carbonDioxide.add(water)), 0.05);
        assertEquals(166.6, kilograms(PetrolAndExhaust.TANK.add(oxygen)), 0.05);
        assertEquals(62.3, PetrolAndExhaust.cloud(carbonDioxide).getInUnit(Volume.Unit.m3), 0.05);
    }

    @Test
    public void testBakingSodaBalloon() {
        Volume balloon = new Volume(1, Volume.Unit.L);
        assertEquals(0.0416, BakingSodaBalloon.gasIn(balloon).si, 0.00005);
        assertEquals(3.5, BakingSodaBalloon.sodaFor(balloon).getInUnit(Mass.Unit.g), 0.05);
        assertEquals(50, BakingSodaBalloon.milliliters(BakingSodaBalloon.vinegarFor(balloon)), 0.5);
    }

    @Test
    public void testMoreAndMoreBakingSoda() {
        double[][] table = {{1, 286}, {2, 573}, {3, 859}, {4, 998}, {5, 998}, {10, 998}};
        for (double[] row : table) {
            assertEquals(row[1], balloon(row[0], 50), 0.5);
        }
        assertEquals(399, balloon(10, 20), 0.5);
        assertEquals(2860, balloon(10, 1000), 10);
        assertEquals(balloon(10, 1000), balloon(10, 144), 1);
    }

    private static List<Element> liquidsAt(double degrees) {
        return SearchThePeriodicTable.liquidsAt(SearchThePeriodicTable.celsius(degrees));
    }

    private static double balloon(double grams, double milliliters) {
        return BakingSodaBalloon.milliliters(
                BakingSodaBalloon.balloonFrom(BakingSodaBalloon.grams(grams), BakingSodaBalloon.milliliters(milliliters)));
    }

    private static double kilograms(Mass mass) {
        return mass.getInUnit(Mass.Unit.kg);
    }
}
