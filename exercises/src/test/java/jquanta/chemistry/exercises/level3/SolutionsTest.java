package jquanta.chemistry.exercises.level3;

import jquanta.chemistry.formula.Compound;
import org.djunits.quantity.Energy;
import org.djunits.quantity.Mass;
import org.djunits.quantity.Volume;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Checks the solutions of level 3.
 */
public class SolutionsTest {

    @Test
    public void testBreathingOnMars() {
        assertEquals(3.78, BreathingOnMars.waterNeeded().getInUnit(Mass.Unit.kg), 0.05);
        assertTrue(BreathingOnMars.energyNeeded().si > 1e6);
    }

    @Test
    public void testEnergyToSplitWater() {
        // 3.36 kg of oxygen is 105 moles of O2, so 420 moles of electrons at 1.23 V: about 50 MJ
        assertEquals(49.9, BreathingOnMars.energyNeeded().getInUnit(Energy.Unit.MJ), 0.2);
        // For each mole of water that is 2 * 96485 * 1.23 = 237 kJ: the Gibbs energy of formation of water
        assertEquals(237.1, BreathingOnMars.energyPerMoleOfWater().kilojoulesPerMole(), 0.5);
    }

    @Test
    public void testDescalingTheKettle() {
        assertTrue(DescalingTheKettle.balanced().isBalanced());
        assertEquals(2, DescalingTheKettle.balanced().reactant(Compound.VINEGAR_ACID.formula()).coefficient());
        assertTrue(DescalingTheKettle.vinegarNeeded().getInUnit(Volume.Unit.L) > 0.1);
        assertTrue(DescalingTheKettle.carbonDioxideVolume().getInUnit(Volume.Unit.L) > 1.0);
    }
}
