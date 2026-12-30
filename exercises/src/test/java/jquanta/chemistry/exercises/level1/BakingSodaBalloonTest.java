package jquanta.chemistry.exercises.level1;

import org.djunits.quantity.AmountOfSubstance;
import org.djunits.quantity.Mass;
import org.djunits.quantity.Volume;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * Checks your methods in BakingSodaBalloon. On this branch, the tests are all switched on.
 */
public class BakingSodaBalloonTest {

    /** A small balloon of half a liter. */
    private static final Volume BALLOON = new Volume(0.5, Volume.Unit.L);

    @Test
    public void testGasIn() {
        AmountOfSubstance gas = BakingSodaBalloon.gasIn(BALLOON);
        Assertions.assertNotNull(gas, "gasIn still returns null");
        Assertions.assertEquals(0.0208, gas.si, 0.0001);
    }

    @Test
    public void testWhatYouNeed() {
        Mass soda = BakingSodaBalloon.sodaFor(BALLOON);
        Assertions.assertNotNull(soda, "sodaFor still returns null");
        Assertions.assertEquals(1.75, soda.getInUnit(Mass.Unit.g), 0.01);
        Volume vinegar = BakingSodaBalloon.vinegarFor(BALLOON);
        Assertions.assertNotNull(vinegar, "vinegarFor still returns null");
        Assertions.assertEquals(25, BakingSodaBalloon.milliliters(vinegar), 0.1);
    }

    @Test
    public void testBalloonFrom() {
        Volume balloon = BakingSodaBalloon.balloonFrom(BakingSodaBalloon.grams(1), BakingSodaBalloon.milliliters(50));
        Assertions.assertNotNull(balloon, "balloonFrom still returns null");
        Assertions.assertEquals(286, BakingSodaBalloon.milliliters(balloon), 1);
        Volume littleVinegar = BakingSodaBalloon.balloonFrom(BakingSodaBalloon.grams(5), BakingSodaBalloon.milliliters(10));
        Assertions.assertEquals(200, BakingSodaBalloon.milliliters(littleVinegar), 1, "The vinegar runs out first");
    }
}
