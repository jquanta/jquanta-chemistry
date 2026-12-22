package jquanta.chemistry.elements;

import org.djunits.quantity.Density;
import org.djunits.quantity.Duration;
import org.djunits.quantity.Mass;
import org.djunits.quantity.Temperature;
import org.junit.jupiter.api.Test;

import java.util.EnumSet;
import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ElementTest {

    @Test
    public void testAll118Elements() {
        assertEquals(118, Element.values().length);
        Set<String> symbols = new HashSet<>();
        for (int z = 1; z <= 118; z++) {
            Element element = Element.byAtomicNumber(z);
            assertEquals(z, element.atomicNumber());
            assertTrue(element.atomicWeight() > 0, element.symbol());
            assertTrue(element.molarMass().gramsPerMole() > 0);
            assertTrue(element.group() >= 1 && element.group() <= 18);
            assertTrue(element.period() >= 1 && element.period() <= 7);
            assertEquals(element, Element.bySymbol(element.symbol()));
            assertEquals(element, Element.bySymbol(element.symbol().toLowerCase()));
            symbols.add(element.symbol());
        }
        assertEquals(118, symbols.size());
    }

    @Test
    public void testWellKnownValues() {
        assertEquals("iron", Element.Fe.elementName());
        assertEquals(26, Element.Fe.atomicNumber());
        assertEquals(55.845, Element.Fe.atomicWeight(), 1e-9);
        assertEquals(1.008, Element.H.molarMass().gramsPerMole(), 1e-9);
        assertEquals(15.999, Element.O.atomicWeight(), 1e-9);
        assertEquals(22.59, Element.Os.density().getInUnit(Density.Unit.g_cm3), 1e-9);
        assertEquals(0.534, Element.Li.density().getInUnit(Density.Unit.g_cm3), 1e-9);
        assertTrue(Element.Fe.isMetal());
        assertFalse(Element.O.isMetal());
        assertEquals(ElementCategory.HALOGEN, Element.Cl.category());
        assertEquals(ElementCategory.NOBLE_GAS, Element.He.category());
        assertEquals(2.20, Element.H.electronegativity(), 1e-9);
        assertEquals(1, Element.Na.oxidationStates()[0]);
        assertEquals(1538 + 273.15, Element.Fe.meltingPointAboveAbsoluteZero().getInUnit(
                org.djunits.quantity.Temperature.Unit.degC), 0.02);
    }

    @Test
    public void testLiquidsAtRoomTemperature() {
        Temperature room = new Temperature(25, Temperature.Unit.degC);
        assertTrue(Element.Hg.isLiquidAt(room));
        assertTrue(Element.Br.isLiquidAt(room));
        assertFalse(Element.Ga.isLiquidAt(room));
        assertFalse(Element.Fe.isLiquidAt(room));
        assertFalse(Element.H.isLiquidAt(room));
    }

    @Test
    public void testUnknownProperty() {
        assertFalse(Element.Og.hasDensity());
        assertThrows(IllegalStateException.class, Element.Og::density);
        assertThrows(IllegalArgumentException.class, () -> Element.byAtomicNumber(0));
        assertThrows(IllegalArgumentException.class, () -> Element.bySymbol("Xx"));
    }

    @Test
    public void testIsotopes() {
        assertTrue(Isotope.C_12.isStable());
        assertFalse(Isotope.C_14.isStable());
        assertEquals("carbon-14", Isotope.C_14.label());
        assertEquals(5730 * 365.25 * 24 * 3600, Isotope.C_14.halfLife().si, 1);
        assertTrue(Isotope.I_131.halfLife().si < Isotope.C_14.halfLife().si);
        assertThrows(IllegalArgumentException.class, () -> Isotope.stable(Element.H, 0));
    }

    @Test
    public void testBoilingPoints() {
        // Liquid nitrogen boils at -195.8 degrees Celsius, which is 77.4 K
        assertTrue(Element.N.hasBoilingPoint());
        assertEquals(-195.795, Element.N.boilingPoint().getInUnit(Temperature.Unit.degC), 1e-9);
        assertEquals(77.355, Element.N.boilingPointAboveAbsoluteZero().getInUnit(Temperature.Unit.K), 0.001);
        // Mercury is a metal, but it boils at only 356.7 degrees Celsius
        assertEquals(356.73, Element.Hg.boilingPoint().getInUnit(Temperature.Unit.degC), 1e-9);
    }

    @Test
    public void testPropertiesThatWeKnowOrNot() {
        assertTrue(Element.Fe.hasDensity());
        assertTrue(Element.Fe.hasMeltingPoint());
        assertTrue(Element.Fe.hasElectronegativity());

        // Noble gases of the first rows have no electronegativity in our table
        assertFalse(Element.He.hasElectronegativity());
        assertThrows(IllegalStateException.class, Element.He::electronegativity);

        // Einsteinium has a known melting point, but no known boiling point
        assertTrue(Element.Es.hasMeltingPoint());
        assertFalse(Element.Es.hasBoilingPoint());
        assertThrows(IllegalStateException.class, Element.Es::boilingPoint);

        assertFalse(Element.Og.hasMeltingPoint());
        assertThrows(IllegalStateException.class, Element.Og::meltingPoint);
    }

    @Test
    public void testNotLiquidIfWeDoNotKnow() {
        // Without a melting point or a boiling point, we cannot say that it is liquid
        Temperature hot = new Temperature(1000, Temperature.Unit.degC);
        assertFalse(Element.Og.isLiquidAt(hot));
        assertFalse(Element.Es.isLiquidAt(hot));
        // Gallium melts at 29.8 degrees Celsius, so it melts in your hand
        assertTrue(Element.Ga.isLiquidAt(new Temperature(37, Temperature.Unit.degC)));
    }

    @Test
    public void testMetals() {
        Set<ElementCategory> metals = EnumSet.of(ElementCategory.ALKALI_METAL, ElementCategory.ALKALINE_EARTH_METAL,
                ElementCategory.TRANSITION_METAL, ElementCategory.POST_TRANSITION_METAL, ElementCategory.LANTHANIDE,
                ElementCategory.ACTINIDE);
        for (ElementCategory category : ElementCategory.values()) {
            assertEquals(metals.contains(category), category.isMetal(), category.name());
            assertFalse(category.toString().isBlank(), category.name());
        }
        assertTrue(Element.Na.isMetal());
        assertTrue(Element.Ca.isMetal());
        assertTrue(Element.Al.isMetal());
        assertTrue(Element.La.isMetal());
        assertTrue(Element.U.isMetal());
        assertFalse(Element.Si.isMetal());
        assertFalse(Element.Cl.isMetal());
        assertFalse(Element.Ne.isMetal());
        assertFalse(Element.Og.isMetal());
    }

    @Test
    public void testOxidationStatesCannotBeChanged() {
        // Iron is often +2 or +3
        int[] iron = Element.Fe.oxidationStates();
        assertTrue(Set.of(2, 3).contains(iron[0]));
        iron[0] = 99;
        assertTrue(Set.of(2, 3).contains(Element.Fe.oxidationStates()[0]));
    }

    @Test
    public void testElementNameAsText() {
        assertEquals(Element.Fe.elementName(), Element.Fe.toString());
        assertEquals("Fe", Element.Fe.symbol());
    }

    @Test
    public void testBadAtomicNumberOrSymbol() {
        assertThrows(IllegalArgumentException.class, () -> Element.byAtomicNumber(119));
        assertThrows(IllegalArgumentException.class, () -> Element.bySymbol(null));
        assertThrows(IllegalArgumentException.class, () -> Element.bySymbol(" "));
        assertEquals(Element.Fe, Element.bySymbol(" FE "));
    }

    @Test
    public void testMassOfOneAtom() {
        // A carbon-12 atom weighs 12 u, which is 1.9926e-26 kg
        assertEquals(1.9926e-26, Isotope.C_12.approximateAtomicMass().getInUnit(Mass.Unit.kg), 0.0001e-26);
        assertEquals(Isotope.C_14.label(), Isotope.C_14.toString());
    }

    @Test
    public void testHalfLives() {
        // Iodine-131 has a half-life of 8.02 days, and radium-226 of 1600 years
        assertEquals(8.02, Isotope.I_131.halfLife().getInUnit(Duration.Unit.day), 1e-9);
        assertEquals(1600 * 365.25, Isotope.RA_226.halfLife().getInUnit(Duration.Unit.day), 1e-6);
        assertEquals(1, Isotope.years(1).getInUnit(Duration.Unit.day) / 365.25, 1e-12);
    }

    @Test
    public void testImpossibleIsotopes() {
        assertThrows(IllegalArgumentException.class, () -> Isotope.stable(null, 12));
        assertThrows(IllegalArgumentException.class, () -> new Isotope(Element.C, 14, null));
        assertThrows(IllegalArgumentException.class, () -> Isotope.radioactive(Element.C, 14, Duration.ZERO));
        assertThrows(IllegalArgumentException.class, () -> Isotope.radioactive(Element.C, 14, Isotope.days(-1)));
    }
}
