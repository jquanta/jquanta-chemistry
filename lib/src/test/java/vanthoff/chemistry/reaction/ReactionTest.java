package vanthoff.chemistry.reaction;

import org.junit.jupiter.api.Test;
import vanthoff.chemistry.formula.Formula;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ReactionTest {

    @Test
    public void testAlreadyBalanced() {
        Reaction water = Reaction.parse("2 H2 + O2 -> 2 H2O");
        assertTrue(water.isBalanced());
        assertEquals(2, water.reactant(Formula.of("H2")).coefficient());
    }

    @Test
    public void testBalanceWaterAndRust() {
        assertEquals("2 H2 + O2 -> 2 H2O", Reaction.unbalanced("H2 + O2", "H2O").balance().toString());
        assertEquals("4 Fe + 3 O2 -> 2 Fe2O3", Reaction.unbalanced("Fe + O2", "Fe2O3").balance().toString());
    }

    @Test
    public void testBalanceCombustion() {
        Reaction octane = Reaction.unbalanced("C8H18 + O2", "CO2 + H2O").balance();
        assertEquals("2 C8H18 + 25 O2 -> 16 CO2 + 18 H2O", octane.toString());
        assertTrue(octane.isBalanced());

        Reaction methane = Reaction.unbalanced("CH4 + O2", "CO2 + H2O").balance();
        assertEquals("CH4 + 2 O2 -> CO2 + 2 H2O", methane.toString());
    }

    @Test
    public void testBalanceHarderEquations() {
        Reaction permanganate = Reaction.unbalanced("KMnO4 + HCl", "KCl + MnCl2 + H2O + Cl2").balance();
        assertTrue(permanganate.isBalanced());
        assertEquals(2, permanganate.reactant(Formula.of("KMnO4")).coefficient());
        assertEquals(16, permanganate.reactant(Formula.of("HCl")).coefficient());
        assertEquals(5, permanganate.product(Formula.of("Cl2")).coefficient());

        Reaction photosynthesis = Reaction.unbalanced("CO2 + H2O", "C6H12O6 + O2").balance();
        assertEquals("6 CO2 + 6 H2O -> C6H12O6 + 6 O2", photosynthesis.toString());
    }

    @Test
    public void testChargeIsConserved() {
        Reaction cell = Reaction.parse("Zn + Cu^2+ -> Zn^2+ + Cu");
        assertTrue(cell.isBalanced());
        Reaction unbalanced = Reaction.parse("Zn + Cu^2+ -> Zn^2+ + Cu");
        assertTrue(unbalanced.balance().isBalanced());
    }

    @Test
    public void testImpossibleAndUnbalanced() {
        Reaction wrong = Reaction.parse("H2 + O2 -> H2O");
        assertFalse(wrong.isBalanced());
        assertThrows(IllegalStateException.class, wrong::requireBalanced);
        assertThrows(IllegalArgumentException.class, () -> Reaction.unbalanced("H2 + O2", "H2O2 + N2").balance());
        assertThrows(IllegalArgumentException.class, () -> Reaction.parse("H2 + O2"));
    }
}
