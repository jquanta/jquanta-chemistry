package jquanta.chemistry.exercises.level1;

import jquanta.chemistry.formula.Formula;
import org.djunits.quantity.Mass;
import org.djunits.quantity.Volume;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

/**
 * Checks your methods in PetrolAndExhaust. The tests are switched off: remove the line with @Disabled to switch one on.
 */
public class PetrolAndExhaustTest {

    /** One kilogram, and not a full tank: so the tests don't give away the answers. */
    private static final Mass KILOGRAM = new Mass(1, Mass.Unit.kg);

    @Disabled("Step 1: remove this line")
    @Test
    public void testBurning() {
        Assertions.assertNotNull(PetrolAndExhaust.burning(), "burning still returns null");
        Assertions.assertTrue(PetrolAndExhaust.burning().isBalanced(), "Count the atoms on both sides again");
    }

    @Disabled("Step 2: remove this line")
    @Test
    public void testMade() {
        Mass carbonDioxide = PetrolAndExhaust.made(Formula.of("CO2"), KILOGRAM);
        Assertions.assertNotNull(carbonDioxide, "made still returns null");
        Assertions.assertEquals(3.08, carbonDioxide.getInUnit(Mass.Unit.kg), 0.01);
    }

    @Disabled("Step 3: remove this line")
    @Test
    public void testOxygenFor() {
        Mass oxygen = PetrolAndExhaust.oxygenFor(KILOGRAM);
        Assertions.assertNotNull(oxygen, "oxygenFor still returns null");
        Mass in = KILOGRAM.add(oxygen);
        Mass out = PetrolAndExhaust.made(Formula.of("CO2"), KILOGRAM).add(PetrolAndExhaust.made(Formula.of("H2O"), KILOGRAM));
        Assertions.assertEquals(in.si, out.si, 0.001, "What goes in must also come out");
    }

    @Disabled("Step 4: remove this line")
    @Test
    public void testCloud() {
        Volume cloud = PetrolAndExhaust.cloud(KILOGRAM);
        Assertions.assertNotNull(cloud, "cloud still returns null");
        Assertions.assertEquals(547, cloud.getInUnit(Volume.Unit.L), 1);
    }
}
