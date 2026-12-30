package jquanta.chemistry.exercises.level3;

import org.djunits.quantity.Energy;
import org.djunits.quantity.Mass;
import org.djunits.quantity.Volume;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Checks the numbers on the pages of level 3.
 */
public class SolutionsTest {

    @Test
    public void testOxygenAndWater() {
        Mass oxygen = BreathingOnMars.oxygenPerDay();
        assertEquals(3.36, oxygen.si, 1e-9);
        assertEquals(3.78, BreathingOnMars.waterFor(oxygen).si, 0.005);
        assertEquals(1.89, BreathingOnMars.waterBack().si, 0.005);
    }

    @Test
    public void testLeastEnergy() {
        // 3.36 kg of oxygen is 105 moles of O2, so 420 moles of electrons at 1.23 V: about 50 MJ
        Energy least = BreathingOnMars.leastEnergyFor(BreathingOnMars.oxygenPerDay());
        assertEquals(49.8, least.getInUnit(Energy.Unit.MJ), 0.05);
        assertEquals(13.8, BreathingOnMars.kilowattHours(least), 0.05);
    }

    @Test
    public void testRealMachines() {
        checkMachine(BreathingOnMars.SPACE_STATION, 9.3, 31.3, 18.4, 31.3);
        checkMachine(BreathingOnMars.MOXIE, 25.0, 84.0, 49.4, 84.0);
        assertEquals(11.7, BreathingOnMars.oxygenPerDay().divide(BreathingOnMars.MOXIE.perDay()).si, 0.05);
    }

    private static void checkMachine(BreathingOnMars.Machine machine, double kilogram, double day, double clear,
            double storm) {
        assertEquals(kilogram, BreathingOnMars.kilowattHours(machine.energyFor(BreathingOnMars.kilograms(1))), 0.05);
        double energy = BreathingOnMars.kilowattHours(machine.energyFor(BreathingOnMars.oxygenPerDay()));
        assertEquals(day, energy, 0.05);
        assertEquals(clear, energy / BreathingOnMars.CLEAR_DAY, 0.05);
        assertEquals(storm, energy / BreathingOnMars.DUST_STORM, 0.05);
    }

    @Test
    public void testTheTank() {
        int[][] table = {{20, 73}, {22, 60}, {24, 47}, {26, 34}, {28, 21}, {30, 8}, {32, 0}};
        for (int[] row : table) {
            assertEquals(row[1], BreathingOnMars.tankFor(row[0]).si, 0.51);
        }
        assertEquals(253, BreathingOnMars.daysToFill(20), 1);
        assertEquals(46, BreathingOnMars.daysToFill(24), 1);
    }

    @Test
    public void testScaleInTheKettle() {
        assertTrue(DescalingTheKettle.boiling().isBalanced());
        assertEquals(0.140, grams(DescalingTheKettle.scaleFrom(DescalingTheKettle.LITER, DescalingTheKettle.AMSTERDAM)), 0.0005);
        assertEquals(0.275, grams(DescalingTheKettle.scaleFrom(DescalingTheKettle.LITER, DescalingTheKettle.LONDON)), 0.0005);
        assertEquals(35.7, liters(DescalingTheKettle.waterFor(DescalingTheKettle.AMSTERDAM)), 0.05);
        assertEquals(18.2, liters(DescalingTheKettle.waterFor(DescalingTheKettle.LONDON)), 0.05);
        assertEquals(18, DescalingTheKettle.daysUntilTooMuch(DescalingTheKettle.AMSTERDAM));
        assertEquals(10, DescalingTheKettle.daysUntilTooMuch(DescalingTheKettle.LONDON));
    }

    @Test
    public void testCleaningTheKettle() {
        assertTrue(DescalingTheKettle.withVinegar().isBalanced());
        assertTrue(DescalingTheKettle.withCitricAcid().isBalanced());
        assertEquals(120, 1000 * liters(DescalingTheKettle.vinegarFor(DescalingTheKettle.TOO_MUCH)), 0.5);
        assertEquals(1.20, liters(DescalingTheKettle.gasFrom(DescalingTheKettle.TOO_MUCH)), 0.005);
        assertEquals(6.4, grams(DescalingTheKettle.citricAcidFor(DescalingTheKettle.TOO_MUCH)), 0.05);
        assertEquals(8.3, grams(DescalingTheKettle.citrateFrom(DescalingTheKettle.TOO_MUCH)), 0.05);
    }

    private static double grams(Mass mass) {
        return DescalingTheKettle.grams(mass);
    }

    private static double liters(Volume volume) {
        return DescalingTheKettle.liters(volume);
    }
}
