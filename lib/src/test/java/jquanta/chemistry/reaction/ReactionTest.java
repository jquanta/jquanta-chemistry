package jquanta.chemistry.reaction;

import jquanta.chemistry.formula.Formula;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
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

    @Test
    public void testIonsInAnEquation() {
        // Silver ions and chloride ions make solid silver chloride
        Reaction silver = Reaction.parse("Ag^+ + Cl^- -> AgCl");
        assertTrue(silver.isBalanced());
        assertEquals(1, silver.reactant(Formula.of("Ag^+")).formula().charge());
        assertEquals(-1, silver.reactant(Formula.of("Cl-")).formula().charge());

        // Without ^, a plus right after the symbol is still a charge
        assertEquals(silver, Reaction.parse("Ag+ + Cl- -> AgCl"));

        // Iron(III) ions and hydroxide ions make rust-colored iron hydroxide
        Reaction rust = Reaction.unbalanced("Fe3+ + OH-", "Fe(OH)3").balance();
        assertEquals(3, rust.reactant(Formula.of("OH-")).coefficient());
        assertEquals(1, rust.product(Formula.of("Fe(OH)3")).coefficient());

        // Ammonium has 4 hydrogen atoms and charge 1+, and its plus is not a separator
        Reaction ammonia = Reaction.parse("NH4+ + OH- -> NH3 + H2O");
        assertTrue(ammonia.isBalanced());
        assertEquals(1, ammonia.reactant(Formula.of("NH4^+")).formula().charge());

        // Barium ions and sulfate ions make barium sulfate, which does not dissolve
        assertTrue(Reaction.parse("Ba2+ + SO42- -> BaSO4").isBalanced());
        assertTrue(Reaction.parse("Cu2+ + 4 NH3 -> [Cu(NH3)4]2+").isBalanced());
    }

    @Test
    public void testOnlyTheChargeIsWrong() {
        // Iron(II) does not become iron(III) by itself: it must give away an electron
        Reaction iron = Reaction.parse("Fe^2+ -> Fe^3+");
        assertFalse(iron.isBalanced());
        assertEquals(1, iron.imbalance().size());
    }

    @Test
    public void testOtherArrows() {
        Reaction water = Reaction.parse("2 H2 + O2 -> 2 H2O");
        assertEquals(water, Reaction.parse("2 H2 + O2 = 2 H2O"));
        assertEquals(water, Reaction.parse("2 H2 + O2 → 2 H2O"));
        assertEquals(water, Reaction.parse("2 H2 + O2 => 2 H2O"));
        assertEquals(water, Reaction.parse("2H2 + O2 -> 2H2O"));
        assertEquals(water.hashCode(), Reaction.unbalanced("H2 + O2", "H2O").balance().hashCode());
    }

    @Test
    public void testBuildFromTerms() {
        Reaction water = Reaction.of(List.of(Reaction.Term.of(2, "H2"), Reaction.Term.of("O2")),
                List.of(Reaction.Term.of(2, "H2O")));
        assertTrue(water.isBalanced());
        assertEquals(Reaction.parse("2 H2 + O2 -> 2 H2O"), water);
        assertEquals(2, water.reactants().size());
        assertEquals(1, water.products().size());
        assertEquals(1, water.reactant(Formula.of("O2")).coefficient());
    }

    @Test
    public void testDifferentReactions() {
        Reaction water = Reaction.parse("2 H2 + O2 -> 2 H2O");
        assertNotEquals(water, Reaction.parse("2 H2 + O2 -> 2 H2O2"));
        assertNotEquals(water, Reaction.parse("H2 + O2 -> H2O2"));
        assertNotEquals(water, (Object) "2 H2 + O2 -> 2 H2O");
    }

    @Test
    public void testCannotBalance() {
        // Hydrogen can never become oxygen
        assertThrows(IllegalArgumentException.class, () -> Reaction.unbalanced("H2", "O2").balance());
        // Hydrogen alone cannot make both water and oxygen: the oxygen atoms have to come from somewhere
        assertThrows(IllegalArgumentException.class, () -> Reaction.unbalanced("H2", "H2O + O2").balance());
    }

    @Test
    public void testSubstanceThatIsNotInTheReaction() {
        Reaction water = Reaction.parse("2 H2 + O2 -> 2 H2O");
        assertThrows(IllegalArgumentException.class, () -> water.reactant(Formula.of("N2")));
        assertThrows(IllegalArgumentException.class, () -> water.product(Formula.of("H2")));
    }

    @Test
    public void testBadEquations() {
        assertThrows(IllegalArgumentException.class, () -> Reaction.parse(null));
        assertThrows(IllegalArgumentException.class, () -> Reaction.parse(" "));
        assertThrows(IllegalArgumentException.class, () -> Reaction.parse("H2 -> H2 -> H2"));
        assertThrows(IllegalArgumentException.class, () -> Reaction.parse(" -> H2O"));
        assertThrows(IllegalArgumentException.class, () -> Reaction.parse("0 H2 + O2 -> H2O"));
        // A number alone is not a substance
        assertThrows(IllegalArgumentException.class, () -> Reaction.parse("2 -> H2"));
        assertThrows(IllegalArgumentException.class, () -> Reaction.unbalanced("+ H2", "H2"));
        assertThrows(IllegalArgumentException.class, () -> new Reaction(null, List.of(Reaction.Term.of("H2O"))));
        assertThrows(IllegalArgumentException.class, () -> new Reaction(List.of(), List.of(Reaction.Term.of("H2O"))));
        assertThrows(IllegalArgumentException.class, () -> new Reaction(List.of(Reaction.Term.of("H2")), null));
        assertThrows(IllegalArgumentException.class, () -> new Reaction(List.of(Reaction.Term.of("H2")), List.of()));
    }

    @Test
    public void testBadTerms() {
        assertThrows(IllegalArgumentException.class, () -> Reaction.Term.of(0, "H2O"));
        assertThrows(IllegalArgumentException.class, () -> new Reaction.Term(1, null));
    }
}
