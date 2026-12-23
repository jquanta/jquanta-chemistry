package jquanta.chemistry.kinetics;

import jquanta.chemistry.quantities.Concentration;
import org.djunits.quantity.AmountOfSubstance;
import org.djunits.quantity.CatalyticActivity;
import org.djunits.quantity.Duration;
import org.djunits.quantity.Volume;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class EnzymeKineticsTest {

    private static final CatalyticActivity FULL_SPEED = new CatalyticActivity(2, CatalyticActivity.Unit.mukat);
    private static final Concentration KM = Concentration.ofMolesPerLiter(0.015);

    @Test
    public void testHalfSpeedAtTheMichaelisConstant() {
        // At [S] = Km, an enzyme works at half of its full speed (Michaelis and Menten, 1913)
        CatalyticActivity speed = EnzymeKinetics.michaelisMenten(FULL_SPEED, KM, KM);
        assertEquals(1, speed.getInUnit(CatalyticActivity.Unit.mukat), 1e-12);
    }

    @Test
    public void testSpeed() {
        // A lot of substrate: almost full speed. 0.150 / (0.015 + 0.150) = 0.909
        Concentration lots = Concentration.ofMolesPerLiter(0.150);
        assertEquals(2 * 0.150 / 0.165, EnzymeKinetics.michaelisMenten(FULL_SPEED, lots, KM)
                .getInUnit(CatalyticActivity.Unit.mukat), 1e-12);
        // No substrate: no speed at all
        assertEquals(0, EnzymeKinetics.michaelisMenten(FULL_SPEED, Concentration.ofMolesPerLiter(0), KM).si(), 0);
        // Without a Michaelis constant, the enzyme works at full speed until the very end
        assertEquals(2, EnzymeKinetics.michaelisMenten(FULL_SPEED, lots, Concentration.ofMolesPerLiter(0))
                .getInUnit(CatalyticActivity.Unit.mukat), 1e-12);
    }

    @Test
    public void testOneKatalIsOneMolePerSecond() {
        AmountOfSubstance converted = new CatalyticActivity(1, CatalyticActivity.Unit.kat)
                .multiply(new Duration(1, Duration.Unit.s));
        assertEquals(1, converted.getInUnit(AmountOfSubstance.Unit.mol), 1e-12);
        // One enzyme unit, 1 µmol per minute, is 16.67 nkat
        CatalyticActivity unit = new AmountOfSubstance(1, AmountOfSubstance.Unit.mumol)
                .divide(new Duration(1, Duration.Unit.min));
        assertEquals(16.67, unit.getInUnit(CatalyticActivity.Unit.nkat), 0.005);
    }

    @Test
    public void testTimeToConvert() {
        // From 0.150 to 0.0015 mol in 1 liter, at 2 µkat with Km = 0.015 mol/L:
        // t = (0.015 · ln(100) + 0.1485) / 2e-6 = (0.069078 + 0.1485) / 2e-6 = 108,789 s
        Duration time = EnzymeKinetics.timeToConvert(new AmountOfSubstance(0.150, AmountOfSubstance.Unit.mol),
                new AmountOfSubstance(0.0015, AmountOfSubstance.Unit.mol), new Volume(1, Volume.Unit.L),
                FULL_SPEED, KM);
        assertEquals(108_789, time.getInUnit(Duration.Unit.s), 1);
    }

    @Test
    public void testTimeToConvertAgreesWithSmallSteps() {
        Volume liter = new Volume(1, Volume.Unit.L);
        AmountOfSubstance start = new AmountOfSubstance(0.150, AmountOfSubstance.Unit.mol);
        AmountOfSubstance end = new AmountOfSubstance(0.010, AmountOfSubstance.Unit.mol);
        Duration step = new Duration(1, Duration.Unit.s);
        AmountOfSubstance left = start;
        int seconds = 0;
        while (left.gt(end)) {
            CatalyticActivity speed = EnzymeKinetics.michaelisMenten(FULL_SPEED, Concentration.of(left, liter), KM);
            left = left.subtract(speed.multiply(step));
            seconds++;
        }
        Duration time = EnzymeKinetics.timeToConvert(start, end, liter, FULL_SPEED, KM);
        assertEquals(time.getInUnit(Duration.Unit.s), seconds, 2);
    }

    @Test
    public void testWrongInput() {
        AmountOfSubstance start = new AmountOfSubstance(1, AmountOfSubstance.Unit.mol);
        Volume liter = new Volume(1, Volume.Unit.L);
        assertThrows(IllegalArgumentException.class, () -> EnzymeKinetics.michaelisMenten(
                FULL_SPEED.negate(), KM, KM));
        assertThrows(IllegalArgumentException.class, () -> EnzymeKinetics.michaelisMenten(FULL_SPEED,
                Concentration.ofMolesPerLiter(0), Concentration.ofMolesPerLiter(0)));
        assertThrows(IllegalArgumentException.class, () -> EnzymeKinetics.timeToConvert(start, AmountOfSubstance.ZERO,
                liter, FULL_SPEED, KM));
        assertThrows(IllegalArgumentException.class, () -> EnzymeKinetics.timeToConvert(start, start.scaleBy(2),
                liter, FULL_SPEED, KM));
        assertThrows(IllegalArgumentException.class, () -> EnzymeKinetics.timeToConvert(start, start.scaleBy(0.5),
                liter, CatalyticActivity.ZERO, KM));
    }
}
