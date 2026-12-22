package jquanta.chemistry.internal;

import org.djunits.quantity.Temperature;
import org.djunits.quantity.TemperatureDifference;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AbsoluteZeroTest {

    @Test
    public void testFreezingPointOfWater() {
        // Water freezes at 0 degrees Celsius, which is 273.15 K above absolute zero
        Temperature freezing = new Temperature(0, Temperature.Unit.degC);
        assertEquals(273.15, AbsoluteZero.distanceTo(freezing).getInUnit(Temperature.Unit.K), 1e-9);

        Temperature back = AbsoluteZero.plus(new TemperatureDifference(273.15, Temperature.Unit.K));
        assertEquals(0, back.getInUnit(Temperature.Unit.degC), 1e-9);
    }

    @Test
    public void testBodyTemperature() {
        // 310.15 K above absolute zero is 37 degrees Celsius
        Temperature body = AbsoluteZero.plus(new TemperatureDifference(310.15, Temperature.Unit.K));
        assertEquals(37, body.getInUnit(Temperature.Unit.degC), 1e-9);
        assertEquals(310.15, AbsoluteZero.distanceTo(body).getInUnit(Temperature.Unit.K), 1e-9);
    }
}
