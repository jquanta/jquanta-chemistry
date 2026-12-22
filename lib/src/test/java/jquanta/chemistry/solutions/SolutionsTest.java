package jquanta.chemistry.solutions;

import jquanta.chemistry.quantities.Concentration;
import jquanta.chemistry.quantities.Ph;
import org.djunits.quantity.Volume;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SolutionsTest {

    @Test
    public void testDilution() {
        Concentration start = Concentration.ofMolesPerLiter(1.0);
        Volume startVolume = new Volume(0.10, Volume.Unit.L);
        Concentration end = Solutions.diluted(start, startVolume, new Volume(1.0, Volume.Unit.L));
        assertEquals(0.10, end.molesPerLiter(), 1e-12);
        assertEquals(1.0, Solutions.volumeAfterDilution(start, startVolume, end).getInUnit(Volume.Unit.L), 1e-9);
    }

    @Test
    public void testStrongAcidAndBase() {
        assertEquals(1, Solutions.phOfStrongAcid(Concentration.ofMolesPerLiter(0.1)).value(), 1e-12);
        assertEquals(13, Solutions.phOfStrongBase(Concentration.ofMolesPerLiter(0.1)).value(), 1e-12);
    }

    @Test
    public void testTitration() {
        Concentration acid = Concentration.ofMolesPerLiter(0.1);
        Concentration base = Concentration.ofMolesPerLiter(0.1);
        Volume acidVolume = new Volume(0.025, Volume.Unit.L);

        Ph start = Solutions.titrationPh(acid, acidVolume, base, Volume.ZERO);
        assertEquals(1, start.value(), 1e-9);

        Ph halfway = Solutions.titrationPh(acid, acidVolume, base, new Volume(0.0125, Volume.Unit.L));
        assertTrue(halfway.value() > 1 && halfway.value() < 7);

        Ph equivalent = Solutions.titrationPh(acid, acidVolume, base, new Volume(0.025, Volume.Unit.L));
        assertEquals(7, equivalent.value(), 1e-9);

        Ph after = Solutions.titrationPh(acid, acidVolume, base, new Volume(0.026, Volume.Unit.L));
        assertTrue(after.isBasic());
        assertEquals(0.025, Solutions.equivalenceVolume(acid, acidVolume, base).getInUnit(Volume.Unit.L), 1e-9);
    }

    @Test
    public void testTitrationJustBeforeTheEnd() {
        // 25 mL of 0.1 mol/L acid with 24 mL of base: 0.1 mmol of acid is left in 49 mL, so pH = -log10(0.1/49) = 2.69
        Concentration acid = Concentration.ofMolesPerLiter(0.1);
        Ph almost = Solutions.titrationPh(acid, new Volume(0.025, Volume.Unit.L), acid, new Volume(0.024, Volume.Unit.L));
        assertEquals(2.69, almost.value(), 0.01);
    }

    @Test
    public void testImpossibleSolutions() {
        Concentration acid = Concentration.ofMolesPerLiter(0.1);
        Volume volume = new Volume(0.1, Volume.Unit.L);
        Concentration none = Concentration.ofMolesPerLiter(0);
        assertThrows(IllegalArgumentException.class, () -> Solutions.diluted(acid, volume, Volume.ZERO));
        assertThrows(IllegalArgumentException.class, () -> Solutions.volumeAfterDilution(acid, volume, none));
        assertThrows(IllegalArgumentException.class, () -> Solutions.phOfStrongBase(none));
    }
}
