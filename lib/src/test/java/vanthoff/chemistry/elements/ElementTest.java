package vanthoff.chemistry.elements;

import org.djunits.quantity.Density;
import org.djunits.quantity.Temperature;
import org.junit.jupiter.api.Test;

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
}
