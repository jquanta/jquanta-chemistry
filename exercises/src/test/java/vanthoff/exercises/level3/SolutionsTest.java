package vanthoff.exercises.level3;

import org.djunits.quantity.Density;
import org.djunits.quantity.Mass;
import org.djunits.quantity.Volume;
import org.junit.jupiter.api.Test;
import vanthoff.chemistry.formula.Compound;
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
    public void testDescalingTheKettle() {
        assertTrue(DescalingTheKettle.balanced().isBalanced());
        assertEquals(2, DescalingTheKettle.balanced().reactant(Compound.VINEGAR_ACID.formula()).coefficient());
        assertTrue(DescalingTheKettle.vinegarNeeded().getInUnit(Volume.Unit.L) > 0.1);
        assertTrue(DescalingTheKettle.carbonDioxideVolume().getInUnit(Volume.Unit.L) > 1.0);
    }
}
