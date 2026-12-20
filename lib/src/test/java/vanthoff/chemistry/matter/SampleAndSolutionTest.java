package vanthoff.chemistry.matter;

import org.djunits.quantity.Mass;
import org.djunits.quantity.Volume;
import org.junit.jupiter.api.Test;
import vanthoff.chemistry.formula.Compound;
import vanthoff.chemistry.quantities.Concentration;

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
}
