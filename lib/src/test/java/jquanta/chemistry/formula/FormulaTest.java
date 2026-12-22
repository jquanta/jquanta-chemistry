package jquanta.chemistry.formula;

import jquanta.chemistry.elements.Element;
import org.djunits.quantity.Mass;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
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

    @Test
    public void testMassOfOneElement() {
        // One mole of water holds 15.999 g of oxygen and 2.016 g of hydrogen
        Formula water = Formula.of("H2O");
        assertEquals(15.999, water.massOf(Element.O).getInUnit(Mass.Unit.g), 1e-9);
        assertEquals(2.016, water.massOf(Element.H).getInUnit(Mass.Unit.g), 1e-9);
        assertEquals(0, water.massOf(Element.C).si, 0);
    }

    @Test
    public void testOtherWaysToWriteAHydrate() {
        // Gypsum, CaSO4·2H2O, is 172.17 g/mol. Some books write the dot as * or as a bullet.
        Formula gypsum = Formula.of("CaSO4·2H2O");
        assertEquals(172.17, gypsum.molarMass().gramsPerMole(), 0.01);
        assertEquals(gypsum, Formula.of("CaSO4*2H2O"));
        assertEquals(gypsum, Formula.of("CaSO4•2H2O"));
        assertEquals(gypsum, Formula.of("CaSO4 · 2 H2O"));

        // Without a number there is one water: CuSO4·H2O
        Formula oneWater = Formula.of("CuSO4·H2O");
        assertEquals(5, oneWater.atomCount(Element.O));
        assertEquals(2, oneWater.atomCount(Element.H));
    }

    @Test
    public void testGroupWithoutANumber() {
        // Bleaching powder, Ca(OCl)Cl, has two chlorine atoms: 126.98 g/mol
        Formula bleachingPowder = Formula.of("Ca(OCl)Cl");
        assertEquals(1, bleachingPowder.atomCount(Element.Ca));
        assertEquals(1, bleachingPowder.atomCount(Element.O));
        assertEquals(2, bleachingPowder.atomCount(Element.Cl));
        assertEquals(126.98, bleachingPowder.molarMass().gramsPerMole(), 0.01);
    }

    @Test
    public void testWaysToWriteACharge() {
        assertEquals(1, Formula.of("Na+").charge());
        assertEquals(-1, Formula.of("Cl-").charge());
        assertEquals(-2, Formula.of("O2-").charge());
        assertEquals(1, Formula.of("O2-").totalAtoms());
        assertEquals(3, Formula.of("Fe+3").charge());
        assertEquals(Formula.of("Fe3+"), Formula.of("Fe^3+"));
        assertEquals(Formula.of("Fe3+"), Formula.of("Fe+3"));

        // With ^, the number before the charge is an atom count: ammonium has 4 hydrogen atoms
        Formula ammonium = Formula.of("NH4^+");
        assertEquals(4, ammonium.atomCount(Element.H));
        assertEquals(1, ammonium.charge());

        Formula cyanide = Formula.of("[Fe(CN)6]^4-");
        assertEquals(1, cyanide.atomCount(Element.Fe));
        assertEquals(6, cyanide.atomCount(Element.C));
        assertEquals(-4, cyanide.charge());
    }

    @Test
    public void testIonFromFormulaAndCharge() {
        Formula sulfate = Formula.ion("SO4", -2);
        assertEquals(-2, sulfate.charge());
        assertEquals(Formula.of("SO4^2-"), sulfate);
        assertEquals(Formula.of("Fe3+"), Formula.ion("Fe", 3));
        assertEquals(Formula.of("OH-"), Formula.ion("OH", -1));
        assertEquals(Formula.of("Na+"), Formula.ion("Na", 1));

        // The text of an ion can be read back as the same ion
        assertEquals(Formula.ion("Fe", 3), Formula.of(Formula.ion("Fe", 3).text()));
        assertEquals(Formula.ion("OH", -1), Formula.of(Formula.ion("OH", -1).text()));

        // Charge 0 is not an ion
        Formula water = Formula.ion("H2O", 0);
        assertFalse(water.isIon());
        assertEquals(Formula.of("H2O"), water);
        assertEquals("H2O", water.text());
    }

    @Test
    public void testSameAtomsButAnotherCharge() {
        // Fe2+ and Fe3+ are both iron, but they are different ions
        assertNotEquals(Formula.of("Fe2+"), Formula.of("Fe3+"));
        assertNotEquals(Formula.of("H2O"), Formula.of("H2O2"));
        assertNotEquals(Formula.of("H2O"), (Object) "H2O");
        assertEquals(Formula.of("H2O").hashCode(), Formula.of(Element.H, 2, Element.O, 1).hashCode());
    }

    @Test
    public void testTextOfABuiltFormula() {
        // The builder leaves out a count of 1, as chemists do
        assertEquals("H2O", Formula.of(Element.H, 2, Element.O, 1).text());
        assertEquals("NaCl", Formula.of(Element.Na, 1, Element.Cl, 1).toString());
        assertEquals("Ca(OH)2", Formula.of("Ca(OH)2").text());

        // The same element twice is added up: C2H5OH is ethanol, C2H6O
        Formula ethanol = Formula.of(Element.C, 2, Element.H, 5, Element.O, 1, Element.H, 1);
        assertEquals(Formula.of("C2H6O"), ethanol);
        assertEquals(Formula.of("C2H5OH"), ethanol);
    }

    @Test
    public void testBadBuilderInput() {
        assertThrows(IllegalArgumentException.class, () -> Formula.of((Object[]) null));
        assertThrows(IllegalArgumentException.class, () -> Formula.of(new Object[0]));
        assertThrows(IllegalArgumentException.class, () -> Formula.of(Element.H, 2, Element.O));
        assertThrows(IllegalArgumentException.class, () -> Formula.of("H", 2, Element.O, 1));
        assertThrows(IllegalArgumentException.class, () -> Formula.of(Element.H, "2", Element.O, 1));
        assertThrows(IllegalArgumentException.class, () -> Formula.of(Element.H, 2.0, Element.O, 1));
    }

    @Test
    public void testMoreBadFormulas() {
        assertThrows(IllegalArgumentException.class, () -> Formula.of((String) null));
        assertThrows(IllegalArgumentException.class, () -> Formula.of("   "));
        // Lowercase is not an element symbol
        assertThrows(IllegalArgumentException.class, () -> Formula.of("h2o"));
        // A number in front is a coefficient of a reaction, not part of a formula
        assertThrows(IllegalArgumentException.class, () -> Formula.of("2H2O"));
        assertThrows(IllegalArgumentException.class, () -> Formula.of("22"));
        // A count must be more than zero
        assertThrows(IllegalArgumentException.class, () -> Formula.of("H0"));
        // Empty groups and groups that are not closed
        assertThrows(IllegalArgumentException.class, () -> Formula.of("Ca()2"));
        assertThrows(IllegalArgumentException.class, () -> Formula.of("Ca(OH-)2"));
        assertThrows(IllegalArgumentException.class, () -> Formula.of("+"));
        // A charge needs a sign, and nothing may come after it
        assertThrows(IllegalArgumentException.class, () -> Formula.of("Fe^2"));
        assertThrows(IllegalArgumentException.class, () -> Formula.of("Fe3+3"));
        assertThrows(IllegalArgumentException.class, () -> Formula.of("Fe^x"));
        // A hydrate has one dot, with water after it
        assertThrows(IllegalArgumentException.class, () -> Formula.of("CuSO4·5H2O·H2O"));
        assertThrows(IllegalArgumentException.class, () -> Formula.of("CuSO4·"));
        // Two substances are not one formula
        assertThrows(IllegalArgumentException.class, () -> Formula.of("Na+Cl-"));
    }

    @Test
    public void testCompoundNeedsANameAndAFormula() {
        Formula salt = Formula.of("NaCl");
        assertThrows(IllegalArgumentException.class, () -> new Compound(null, salt));
        assertThrows(IllegalArgumentException.class, () -> new Compound(" ", salt));
        assertThrows(IllegalArgumentException.class, () -> new Compound("table salt", null));
    }

    @Test
    public void testCompoundTextShowsNameAndFormula() {
        String text = Compound.TABLE_SALT.toString();
        assertTrue(text.contains(Compound.TABLE_SALT.name()));
        assertTrue(text.contains(Compound.TABLE_SALT.formula().text()));
    }
}
