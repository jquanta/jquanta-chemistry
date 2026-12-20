package vanthoff.chemistry.formula;

import org.junit.jupiter.api.Test;
import vanthoff.chemistry.elements.Element;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class FormulaTest {

    @Test
    public void testWater() {
        Formula water = Formula.of("H2O");
        assertEquals(2, water.atomCount(Element.H));
        assertEquals(1, water.atomCount(Element.O));
        assertEquals(3, water.totalAtoms());
        assertEquals(18.015, water.molarMass().gramsPerMole(), 1e-9);
        assertEquals(15.999 / 18.015, water.massFraction(Element.O), 1e-12);
        assertEquals(0, water.massFraction(Element.C), 0);
    }

    @Test
    public void testNestedGroupsAndHydrates() {
        Formula lime = Formula.of("Ca(OH)2");
        assertEquals(1, lime.atomCount(Element.Ca));
        assertEquals(2, lime.atomCount(Element.O));
        assertEquals(2, lime.atomCount(Element.H));
        assertEquals(74.092, lime.molarMass().gramsPerMole(), 1e-9);

        Formula cyanide = Formula.of("K4[Fe(CN)6]");
        assertEquals(4, cyanide.atomCount(Element.K));
        assertEquals(1, cyanide.atomCount(Element.Fe));
        assertEquals(6, cyanide.atomCount(Element.C));
        assertEquals(6, cyanide.atomCount(Element.N));

        Formula alum = Formula.of("Al2(SO4)3");
        assertEquals(2, alum.atomCount(Element.Al));
        assertEquals(3, alum.atomCount(Element.S));
        assertEquals(12, alum.atomCount(Element.O));

        Formula blue = Formula.of("CuSO4·5H2O");
        assertEquals(1, blue.atomCount(Element.Cu));
        assertEquals(1, blue.atomCount(Element.S));
        assertEquals(9, blue.atomCount(Element.O));
        assertEquals(10, blue.atomCount(Element.H));
        assertEquals(blue.atoms(), Formula.of("CuSO4.5H2O").atoms());
    }

    @Test
    public void testBuilderAndIons() {
        Formula built = Formula.of(Element.H, 2, Element.O, 1);
        assertEquals(Formula.of("H2O"), built);
        assertEquals(3, Formula.of("Fe3+").charge());
        assertEquals(-2, Formula.of("SO4^2-").charge());
        assertEquals(-1, Formula.of("OH-").charge());
        assertTrue(Formula.of("Fe3+").isIon());
    }

    @Test
    public void testCompounds() {
        assertEquals(58.44, Compound.TABLE_SALT.molarMass().gramsPerMole(), 0.01);
        assertEquals(84.007, Compound.BAKING_SODA.molarMass().gramsPerMole(), 0.01);
        assertEquals(100.086, Compound.CHALK.molarMass().gramsPerMole(), 0.01);
        assertEquals(342.297, Compound.SUGAR.molarMass().gramsPerMole(), 0.02);
    }

    @Test
    public void testBadFormulas() {
        assertThrows(IllegalArgumentException.class, () -> Formula.of(""));
        assertThrows(IllegalArgumentException.class, () -> Formula.of("H2O)"));
        assertThrows(IllegalArgumentException.class, () -> Formula.of("Ca(OH2"));
        assertThrows(IllegalArgumentException.class, () -> Formula.of("Xx2"));
        assertThrows(IllegalArgumentException.class, () -> Formula.of(Element.H, 0, Element.O, 1));
    }
}
