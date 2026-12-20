package vanthoff.exercises.solutions;

import org.djunits.quantity.Density;
import org.djunits.quantity.Mass;
import org.djunits.quantity.Volume;
import org.junit.jupiter.api.Test;
import vanthoff.chemistry.elements.Element;
import vanthoff.chemistry.formula.Compound;
import vanthoff.exercises.solutions.level1.BakingSodaBalloon;
import vanthoff.exercises.solutions.level1.PetrolAndExhaust;
import vanthoff.exercises.solutions.level1.SearchThePeriodicTable;
import vanthoff.exercises.solutions.level1.WhatAreYouMadeOf;
import vanthoff.exercises.solutions.level2.DropByDrop;
import vanthoff.exercises.solutions.level2.InstantColdPack;
import vanthoff.exercises.solutions.level2.MysteryWhitePowder;
import vanthoff.exercises.solutions.level2.TheBetterLemonBattery;
import vanthoff.exercises.solutions.level3.BreathingOnMars;
import vanthoff.exercises.solutions.level3.DescalingTheKettle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ExerciseSolutionsTest {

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

    @Test
    public void testBetterLemonBattery() {
        Element[] pair = TheBetterLemonBattery.bestPair();
        assertTrue(pair[0] == Element.Li || pair[1] == Element.Li);
        assertTrue(pair[0] == Element.Au || pair[1] == Element.Au);
        assertEquals(4.54, TheBetterLemonBattery.bestVoltage().si, 0.01);
    }

    @Test
    public void testDropByDrop() {
        assertEquals(1, DropByDrop.phAfter(Volume.ZERO).value(), 1e-9);
        assertEquals(7, DropByDrop.phAfter(new Volume(0.025, Volume.Unit.L)).value(), 1e-9);
        assertTrue(DropByDrop.phAfter(new Volume(0.026, Volume.Unit.L)).isBasic());
        double before = DropByDrop.phAfter(new Volume(0.024, Volume.Unit.L)).value();
        double after = DropByDrop.phAfter(new Volume(0.026, Volume.Unit.L)).value();
        assertTrue(after - before > 4, "the pH cliff should jump by several units");
    }

    @Test
    public void testMysteryWhitePowder() {
        assertEquals(Compound.TABLE_SALT, MysteryWhitePowder.identify(0, 0, 0, 39.3, 0, 60.7));
        assertEquals(Compound.SUGAR, MysteryWhitePowder.identify(42.1, 6.5, 51.4, 0, 0, 0));
        assertEquals(Compound.BAKING_SODA, MysteryWhitePowder.identify(14.3, 1.2, 57.1, 27.4, 0, 0));
        assertEquals(Compound.CHALK, MysteryWhitePowder.identify(12.0, 0, 48.0, 0, 40.0, 0));
    }

    @Test
    public void testInstantColdPack() {
        Mass salt = InstantColdPack.saltNeeded(new Volume(0.250, Volume.Unit.L), 15);
        assertEquals(49, salt.getInUnit(Mass.Unit.g), 1.5);
    }

    @Test
    public void testBreathingOnMars() {
        assertEquals(3.78, BreathingOnMars.waterNeeded().getInUnit(Mass.Unit.kg), 0.05);
        assertTrue(BreathingOnMars.energyNeeded().si > 1e6);
    }

    @Test
    public void testDescalingTheKettle() {
        assertTrue(DescalingTheKettle.balanced().isBalanced());
        assertEquals(2, DescalingTheKettle.balanced().reactant(Compound.VINEGAR_ACID.formula()).coefficient());
        assertTrue(DescalingTheKettle.vinegarNeeded().getInUnit(Volume.Unit.L) > 0.1);
        assertTrue(DescalingTheKettle.carbonDioxideVolume().getInUnit(Volume.Unit.L) > 1.0);
    }
}
