package jquanta.chemistry.gases;

import org.djunits.quantity.AmountOfSubstance;
import org.djunits.quantity.Pressure;
import org.djunits.quantity.Temperature;
import org.djunits.quantity.Volume;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class GasLawsTest {

    private static final Pressure ATMOSPHERE = new Pressure(1, Pressure.Unit.atm);
    private static final Temperature FREEZING = new Temperature(0, Temperature.Unit.degC);
    private static final AmountOfSubstance ONE_MOLE = new AmountOfSubstance(1, AmountOfSubstance.Unit.mol);

    @Test
    public void testOneMole() {
        Volume volume = GasLaws.volume(ONE_MOLE, ATMOSPHERE, FREEZING);
        assertEquals(22.414, volume.getInUnit(Volume.Unit.L), 0.001);
        assertEquals(1, GasLaws.pressure(ONE_MOLE, volume, FREEZING).getInUnit(Pressure.Unit.atm), 1e-9);
        assertEquals(1, GasLaws.amount(ATMOSPHERE, volume, FREEZING).si, 1e-9);
        assertEquals(22.414, GasLaws.molarVolume(ATMOSPHERE, FREEZING).getInUnit(Volume.Unit.L), 0.001);
    }

    @Test
    public void testPressureAfterWarming() {
        Temperature hot = new Temperature(273.15, Temperature.Unit.degC);
        assertEquals(2, GasLaws.pressureAfterWarming(ATMOSPHERE, FREEZING, hot).getInUnit(Pressure.Unit.atm), 1e-9);
    }

    @Test
    public void testBoyleAndDalton() {
        Volume balloon = new Volume(6, Volume.Unit.L);
        assertEquals(3, GasLaws.volumeAfterSqueezing(balloon, ATMOSPHERE, ATMOSPHERE.scaleBy(2)).getInUnit(Volume.Unit.L), 1e-9);

        AmountOfSubstance oxygen = new AmountOfSubstance(1, AmountOfSubstance.Unit.mol);
        AmountOfSubstance nitrogen = new AmountOfSubstance(4, AmountOfSubstance.Unit.mol);
        Pressure partial = GasLaws.partialPressure(oxygen, oxygen.add(nitrogen), ATMOSPHERE);
        assertEquals(0.2, partial.getInUnit(Pressure.Unit.atm), 1e-9);
    }

    @Test
    public void testNoGasAtAll() {
        assertThrows(IllegalArgumentException.class,
                () -> GasLaws.partialPressure(AmountOfSubstance.ZERO, AmountOfSubstance.ZERO, ATMOSPHERE));
    }
}
