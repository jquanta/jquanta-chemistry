package jquanta.chemistry.matter;

import jquanta.chemistry.formula.Compound;
import jquanta.chemistry.formula.Formula;
import jquanta.chemistry.quantities.Concentration;
import org.djunits.quantity.AmountOfSubstance;
import org.djunits.quantity.Mass;
import org.djunits.quantity.Volume;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class SampleAndSolutionTest {

    @Test
    public void testSampleFromMass() {
        Sample water = Sample.of("H2O", new Mass(18.015, Mass.Unit.g));
        assertEquals(1, water.amount().si, 1e-9);
        assertEquals(18.015, water.mass().getInUnit(Mass.Unit.g), 1e-9);
    }

    @Test
    public void testSolution() {
        Solution salt = Solution.of(Compound.TABLE_SALT.formula(), Concentration.ofMolesPerLiter(0.10),
                new Volume(0.50, Volume.Unit.L));
        assertEquals(0.05, salt.amount().si, 1e-12);
        Solution weaker = salt.dilutedTo(new Volume(1.0, Volume.Unit.L));
        assertEquals(0.05, weaker.concentration().molesPerLiter(), 1e-12);
        assertEquals(0.05, weaker.amount().si, 1e-12);
    }

    @Test
    public void testCannotAddDifferentSamples() {
        Sample water = Sample.of("H2O", new Mass(18, Mass.Unit.g));
        Sample salt = Sample.of("NaCl", new Mass(58, Mass.Unit.g));
        assertThrows(IllegalArgumentException.class, () -> water.plus(salt));
    }

    @Test
    public void testAddSamplesOfWater() {
        // One mole of water and one more mole is 2 moles, or 36.03 grams
        Sample water = Sample.of(Formula.of("H2O"), new AmountOfSubstance(1, AmountOfSubstance.Unit.mol));
        Sample more = water.plus(water);
        assertEquals(2, more.amount().si, 1e-12);
        assertEquals(36.03, more.mass().getInUnit(Mass.Unit.g), 1e-9);
        assertEquals(Formula.of("H2O"), more.formula());
    }

    @Test
    public void testSolutionFromMass() {
        // 5.844 g of table salt in 100 mL of solution is 0.1 mol, so 1.0 mol/L
        Formula salt = Compound.TABLE_SALT.formula();
        Solution brine = Solution.of(salt, new Mass(5.844, Mass.Unit.g), new Volume(0.100, Volume.Unit.L));
        assertEquals(1.0, brine.concentration().molesPerLiter(), 1e-3);
        assertEquals(5.844, brine.mass().getInUnit(Mass.Unit.g), 1e-9);
        assertEquals(0.1, brine.sample().amount().si, 1e-4);
        assertEquals(salt, brine.sample().formula());

        Solution sameBrine = Solution.of("NaCl", brine.concentration(), brine.volume());
        assertEquals(brine.mass().si, sameBrine.mass().si, 1e-12);
    }

    @Test
    public void testImpossibleSamplesAndSolutions() {
        Formula water = Formula.of("H2O");
        Concentration weak = Concentration.ofMolesPerLiter(0.1);
        Volume oneLiter = new Volume(1, Volume.Unit.L);
        AmountOfSubstance oneMole = new AmountOfSubstance(1, AmountOfSubstance.Unit.mol);

        assertThrows(IllegalArgumentException.class, () -> new Sample(null, oneMole));
        assertThrows(IllegalArgumentException.class, () -> new Sample(water, null));
        assertThrows(IllegalArgumentException.class,
                () -> new Sample(water, new AmountOfSubstance(-1, AmountOfSubstance.Unit.mol)));

        assertThrows(IllegalArgumentException.class, () -> new Solution(null, weak, oneLiter));
        assertThrows(IllegalArgumentException.class, () -> new Solution(water, null, oneLiter));
        assertThrows(IllegalArgumentException.class, () -> new Solution(water, weak, null));
        assertThrows(IllegalArgumentException.class, () -> new Solution(water, weak, Volume.ZERO));
    }
}
