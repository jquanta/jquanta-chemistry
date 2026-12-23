package jquanta.chemistry.exercises.level2;

import jquanta.chemistry.formula.Compound;
import jquanta.chemistry.kinetics.EnzymeKinetics;
import org.djunits.quantity.AmountOfSubstance;
import org.djunits.quantity.CatalyticActivity;
import org.djunits.quantity.Duration;
import org.djunits.quantity.Mass;
import org.junit.jupiter.api.Test;

import static jquanta.chemistry.exercises.level2.LactoseFreeMilk.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Checks every answer on the page of Lactose-free milk.
 */
public class LactoseFreeMilkTest {

    private static final AmountOfSubstance FREE = lactoseLeft(MILK, LACTOSE_FREE);

    @Test
    public void testStep1LactoseInALiter() {
        assertEquals(342.30, LACTOSE.molarMass().gramsPerMole(), 0.01);
        assertEquals(Compound.SUGAR.formula(), LACTOSE, "the same atoms as table sugar");
        assertEquals(1030, milkMass(MILK).getInUnit(Mass.Unit.g), 1e-9);
        assertEquals(49.4, lactoseMass(MILK).getInUnit(Mass.Unit.g), 0.05);
        assertEquals(0.144, lactose(MILK).getInUnit(AmountOfSubstance.Unit.mol), 0.0005);
    }

    @Test
    public void testStep2HowMuchMayBeLeft() {
        assertEquals(0.103, mostLactoseLeft(MILK, LACTOSE_FREE).getInUnit(Mass.Unit.g), 0.0005);
        assertEquals(0.30, FREE.getInUnit(AmountOfSubstance.Unit.mmol), 0.005);
        assertEquals(99.79, 100 * partToSplit(MILK, LACTOSE_FREE), 0.005);
    }

    @Test
    public void testStep3FullSpeed() {
        CatalyticActivity fullSpeed = fullSpeedFor(MILK, IN_THE_TANK);
        assertEquals(1.67, fullSpeed.getInUnit(CatalyticActivity.Unit.mukat), 0.005);
        assertEquals(100, fullSpeed.multiply(new Duration(1, Duration.Unit.min))
                .getInUnit(AmountOfSubstance.Unit.mumol), 0.5);
    }

    @Test
    public void testStep4SlowerAtTheEnd() {
        CatalyticActivity fullSpeed = fullSpeedFor(MILK, IN_THE_TANK);
        Duration half = timeUntil(MILK, fullSpeed, lactose(MILK).scaleBy(0.5));
        Duration free = timeUntil(MILK, fullSpeed, FREE);
        assertEquals(13.8, half.getInUnit(Duration.Unit.h), 0.05);
        assertEquals(39.4, free.getInUnit(Duration.Unit.h), 0.05);
        assertEquals(25.6, free.subtract(half).getInUnit(Duration.Unit.h), 0.05);
        // One minute at a time gives almost the same as the exact formula
        Duration exact = EnzymeKinetics.timeToConvert(lactose(MILK), FREE, MILK, fullSpeed, MICHAELIS_CONSTANT);
        assertEquals(exact.getInUnit(Duration.Unit.h), free.getInUnit(Duration.Unit.h), 0.05);
        // After 24 hours, a lot is still left
        AmountOfSubstance after24Hours = lactoseLeftAfter(MILK, fullSpeed, IN_THE_TANK);
        assertEquals(8.9, LACTOSE.molarMass().multiply(after24Hours).getInUnit(Mass.Unit.g), 0.05);
        // Fast at the start, slow at the end
        assertEquals(0.91, partOfFullSpeed(lactose(MILK)), 0.005);
        assertEquals(0.02, partOfFullSpeed(FREE), 0.005);
    }

    @Test
    public void testStep5EnoughEnzyme() {
        CatalyticActivity enough = enoughEnzymeFor(MILK, IN_THE_TANK);
        assertEquals(2.74, enough.getInUnit(CatalyticActivity.Unit.mukat), 0.005);
        assertEquals(1.64, enough.divide(fullSpeedFor(MILK, IN_THE_TANK)).si(), 0.005);
        assertTrue(timeUntil(MILK, enough, FREE).le(IN_THE_TANK));
        assertTrue(timeUntil(MILK, enough.subtract(A_BIT_MORE), FREE).gt(IN_THE_TANK));
    }

    @Test
    public void testStep6FridgeOrRoomTemperature() {
        assertEquals(218_880, UNITS_IN_THE_FRIDGE * TIME_IN_THE_FRIDGE.getInUnit(Duration.Unit.h), 1e-6);
        assertEquals(56_160, UNITS_AT_ROOM_TEMPERATURE * TIME_AT_ROOM_TEMPERATURE.getInUnit(Duration.Unit.h), 1e-6);
        assertEquals(3.9, fasterAtRoomTemperature(), 0.05);
        assertEquals(2.5, perTenDegrees(), 0.05);
        assertEquals(3.9, Math.pow(perTenDegrees(), 1.5), 0.05);
        // Twice the enzyme
        CatalyticActivity twice = enoughEnzymeFor(MILK, IN_THE_TANK).scaleBy(2);
        assertEquals(5.48, twice.getInUnit(CatalyticActivity.Unit.mukat), 0.005);
        assertEquals(12.0, timeUntil(MILK, twice, FREE).getInUnit(Duration.Unit.h), 0.05);
    }

    @Test
    public void testExtraChallenges() {
        CatalyticActivity fullSpeed = fullSpeedFor(MILK, IN_THE_TANK);
        CatalyticActivity enough = enoughEnzymeFor(MILK, IN_THE_TANK);
        // Another lactase
        assertEquals(65, timeUntil(MILK, enough, FREE, OTHER_MICHAELIS_CONSTANT).getInUnit(Duration.Unit.h), 0.5);
        assertEquals(7.39, enoughEnzymeFor(MILK, IN_THE_TANK, OTHER_MICHAELIS_CONSTANT)
                .getInUnit(CatalyticActivity.Unit.mukat), 0.005);
        // Lactose-reduced
        assertEquals(23.0, timeUntil(MILK, fullSpeed, lactoseLeft(MILK, LACTOSE_REDUCED))
                .getInUnit(Duration.Unit.h), 0.05);
        // Sweeter and heavier
        Mass sugars = sugarsAfterSplitting(MILK);
        assertEquals(52.0, sugars.getInUnit(Mass.Unit.g), 0.05);
        assertEquals(26.0, sugars.getInUnit(Mass.Unit.g) / 2, 0.05);
        assertEquals(2.6, sugars.subtract(lactoseMass(MILK)).getInUnit(Mass.Unit.g), 0.05);
        // The label
        CatalyticActivity label = asIfMicromolesPerMinute(UNITS_IN_THE_FRIDGE);
        assertEquals(152, label.getInUnit(CatalyticActivity.Unit.mukat), 0.5);
        assertEquals(56, label.divide(enough).si(), 0.5);
    }
}
