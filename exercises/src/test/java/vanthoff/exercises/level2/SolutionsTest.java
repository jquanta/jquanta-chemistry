package vanthoff.exercises.level2;

import org.djunits.quantity.Density;
import org.djunits.quantity.Mass;
import org.djunits.quantity.Volume;
import org.junit.jupiter.api.Test;
import vanthoff.chemistry.elements.Element;
import vanthoff.chemistry.formula.Compound;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Checks the solutions of level 2.
 */
public class SolutionsTest {

    @Test
    public void testBetterLemonBattery() {
        Element[] pair = TheBetterLemonBattery.bestPair();
        assertTrue(pair[0] == Element.Li || pair[1] == Element.Li);
        assertTrue(pair[0] == Element.Au || pair[1] == Element.Au);
        assertEquals(4.54, TheBetterLemonBattery.bestVoltage().si, 0.01);
    }

    @Test
    public void testDropByDrop() {
        assertEquals(1, DropByDrop.phAfter(Volume.ZERO).value(), 1e-9);
        assertEquals(7, DropByDrop.phAfter(new Volume(0.025, Volume.Unit.L)).value(), 1e-9);
        assertTrue(DropByDrop.phAfter(new Volume(0.026, Volume.Unit.L)).isBasic());
        double before = DropByDrop.phAfter(new Volume(0.024, Volume.Unit.L)).value();
        double after = DropByDrop.phAfter(new Volume(0.026, Volume.Unit.L)).value();
        assertTrue(after - before > 4, "the pH cliff should jump by several units");
    }

    @Test
    public void testMysteryWhitePowder() {
        assertEquals(Compound.TABLE_SALT, MysteryWhitePowder.identify(0, 0, 0, 39.3, 0, 60.7));
        assertEquals(Compound.SUGAR, MysteryWhitePowder.identify(42.1, 6.5, 51.4, 0, 0, 0));
        assertEquals(Compound.BAKING_SODA, MysteryWhitePowder.identify(14.3, 1.2, 57.1, 27.4, 0, 0));
        assertEquals(Compound.CHALK, MysteryWhitePowder.identify(12.0, 0, 48.0, 0, 40.0, 0));
    }

    @Test
    public void testInstantColdPack() {
        Mass salt = InstantColdPack.saltNeeded(new Volume(0.250, Volume.Unit.L), 15);
        assertEquals(49, salt.getInUnit(Mass.Unit.g), 1.5);
    }
}
