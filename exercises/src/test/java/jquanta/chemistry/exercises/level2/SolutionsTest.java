package jquanta.chemistry.exercises.level2;

import jquanta.chemistry.electrochemistry.Electrochemistry;
import jquanta.chemistry.elements.Element;
import jquanta.chemistry.exercises.level2.InstantColdPack.Salt;
import jquanta.chemistry.formula.Compound;
import org.djunits.quantity.ElectricCharge;
import org.djunits.quantity.Energy;
import org.djunits.quantity.Mass;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Checks the numbers on the pages of level 2.
 */
public class SolutionsTest {

    @Test
    public void testBestPair() {
        assertEquals(1.10, Electrochemistry.cellVoltage(Element.Zn, Element.Cu).si, 0.005);
        TheBetterLemonBattery.Pair best = TheBetterLemonBattery.bestPair(TheBetterLemonBattery.METALS);
        assertEquals(Element.Li, best.first());
        assertEquals(Element.Au, best.second());
        assertEquals(4.54, best.voltage().si, 0.005);
        TheBetterLemonBattery.Pair kitchen = TheBetterLemonBattery.bestPair(List.of(Element.Mg, Element.Al, Element.Zn,
                Element.Fe, Element.Ni, Element.Sn, Element.Cu, Element.Ag));
        assertEquals(Element.Mg, kitchen.first());
        assertEquals(Element.Ag, kitchen.second());
        assertEquals(3.17, kitchen.voltage().si, 0.005);
    }

    @Test
    public void testOneGramOfMetal() {
        Map<Element, double[]> table = Map.of(
                Element.Li, new double[] {3.86, 3.38, 13.05}, Element.K, new double[] {0.69, 3.26, 2.23},
                Element.Ca, new double[] {1.34, 3.21, 4.29}, Element.Na, new double[] {1.17, 3.05, 3.56},
                Element.Mg, new double[] {2.21, 2.71, 5.98}, Element.Al, new double[] {2.98, 2.00, 5.96},
                Element.Zn, new double[] {0.82, 1.10, 0.90}, Element.Fe, new double[] {0.96, 0.78, 0.75});
        Mass gram = TheBetterLemonBattery.GRAM;
        table.forEach((metal, row) -> {
            assertEquals(row[0], TheBetterLemonBattery.chargeIn(gram, metal).getInUnit(ElectricCharge.Unit.Ah), 0.006);
            assertEquals(row[1], Electrochemistry.cellVoltage(metal, Element.Cu).si, 0.006);
            assertEquals(row[2], TheBetterLemonBattery.energyIn(gram, metal).getInUnit(Energy.Unit.Wh), 0.006);
        });
    }

    @Test
    public void testDropByDrop() {
        double[][] table = {{0, 1.00}, {10, 1.37}, {20, 1.95}, {24, 2.69}, {24.95, 4.00}, {25, 7.00}, {25.05, 10.00},
                {26, 11.29}, {30, 11.96}, {50, 12.52}};
        for (double[] row : table) {
            assertEquals(row[1], DropByDrop.phAfter(DropByDrop.milliliters(row[0])).value(), 0.006);
        }
        assertEquals(20.46, DropByDrop.baseUntil(2), 1e-9);
        assertEquals(24.51, DropByDrop.baseUntil(3), 1e-9);
        assertEquals(24.96, DropByDrop.baseUntil(4), 1e-9);
        assertEquals(0.0692, DropByDrop.acidFrom(DropByDrop.milliliters(17.3)).molesPerLiter(), 1e-6);
    }

    @Test
    public void testMysteryWhitePowder() {
        assertEquals(List.of("table salt"), jar("A"));
        assertEquals(List.of("baking soda"), jar("B"));
        assertEquals(List.of("grape sugar"), jar("C"));
        assertEquals(List.of("sugar", "milk sugar"), jar("D"));
        assertEquals(List.of("citric acid"), jar("E"));
        Compound citricAcid = MysteryWhitePowder.POWDERS.getLast();
        assertEquals(18.0, MysteryWhitePowder.distance(citricAcid, MysteryWhitePowder.JARS.get("E")), 0.05);
        for (String name : List.of("A", "B", "C", "D")) {
            Map<Element, Double> jar = MysteryWhitePowder.JARS.get(name);
            assertTrue(MysteryWhitePowder.distance(MysteryWhitePowder.closest(jar).getFirst(), jar) < 0.4);
        }
    }

    private static List<String> jar(String letter) {
        return MysteryWhitePowder.closest(MysteryWhitePowder.JARS.get(letter)).stream().map(Compound::name).toList();
    }

    @Test
    public void testABagWithTwoPowders() {
        Compound citricAcid = MysteryWhitePowder.POWDERS.getLast();
        for (Element element : MysteryWhitePowder.ELEMENTS) {
            double half = (MysteryWhitePowder.percent(Compound.BAKING_SODA, element)
                    + MysteryWhitePowder.percent(citricAcid, element)) / 2;
            assertEquals(half, MysteryWhitePowder.JARS.get("E").getOrDefault(element, 0.0), 0.3);
        }
    }

    @Test
    public void testALabThatMakesErrors() {
        Compound grapeSugar = MysteryWhitePowder.POWDERS.get(2);
        assertEquals(100, 100 * MysteryWhitePowder.howOftenRight(Compound.SUGAR, 0.4), 0.5);
        assertEquals(76, 100 * MysteryWhitePowder.howOftenRight(Compound.SUGAR, 2), 1);
        assertEquals(69, 100 * MysteryWhitePowder.howOftenRight(grapeSugar, 2), 1);
        assertEquals(61, 100 * MysteryWhitePowder.howOftenRight(Compound.SUGAR, 5), 1);
        assertEquals(36, 100 * MysteryWhitePowder.howOftenRight(grapeSugar, 5), 1);
        assertEquals(97, 100 * MysteryWhitePowder.howOftenRight(Compound.BAKING_SODA, 5), 1);
        assertEquals(100, 100 * MysteryWhitePowder.howOftenRight(Compound.TABLE_SALT, 5), 0.5);
    }

    @Test
    public void testInstantColdPack() {
        assertEquals(15.7, InstantColdPack.heat(InstantColdPack.WATER, InstantColdPack.COLDER).getInUnit(Energy.Unit.kJ), 0.05);
        Map<Salt, double[]> table = Map.of(
                Salt.AMMONIUM_NITRATE, new double[] {48.9, 295, -15.3}, Salt.UREA, new double[] {61.5, 167, -12.2},
                Salt.AMMONIUM_CHLORIDE, new double[] {56.8, 74, -13.2}, Salt.POTASSIUM_CHLORIDE, new double[] {68.0, 70, -11.0},
                Salt.TABLE_SALT, new double[] {236.4, 89, -3.2}, Salt.CALCIUM_CHLORIDE, new double[] {21.4, 149, 35.0});
        table.forEach((salt, row) -> {
            Mass needed = InstantColdPack.needed(salt, InstantColdPack.WATER, InstantColdPack.COLDER);
            assertEquals(row[0], needed.getInUnit(Mass.Unit.g), 0.06);
            assertEquals(row[1], InstantColdPack.canDissolve(salt, InstantColdPack.WATER).getInUnit(Mass.Unit.g), 0.6);
            assertEquals(row[2], InstantColdPack.warming(salt, InstantColdPack.grams(50), InstantColdPack.WATER), 0.06);
        });
    }

    @Test
    public void testRealPacks() {
        assertEquals(-23.0, InstantColdPack.warming(Salt.AMMONIUM_NITRATE, InstantColdPack.grams(30),
                InstantColdPack.grams(100)), 0.05);
        assertEquals(70.0, InstantColdPack.warming(Salt.CALCIUM_CHLORIDE, InstantColdPack.grams(40),
                InstantColdPack.grams(100)), 0.05);
        assertEquals(-5.7, InstantColdPack.warming(Salt.TABLE_SALT,
                InstantColdPack.canDissolve(Salt.TABLE_SALT, InstantColdPack.WATER), InstantColdPack.WATER), 0.05);
    }
}
