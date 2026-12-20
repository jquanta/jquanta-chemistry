package vanthoff.chemistry.electrochemistry;

import org.djunits.quantity.AmountOfSubstance;
import org.djunits.quantity.Duration;
import org.djunits.quantity.ElectricCharge;
import org.djunits.quantity.ElectricCurrent;
import org.djunits.quantity.ElectricPotential;
import org.djunits.quantity.Energy;
import org.junit.jupiter.api.Test;
import vanthoff.chemistry.elements.Element;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ElectrochemistryTest {

    @Test
    public void testDaniellCell() {
        // Zinc and copper: 0.34 - (-0.76) = 1.10 V
        assertEquals(1.10, Electrochemistry.cellVoltage(Element.Zn, Element.Cu).si, 1e-9);
        assertEquals(Element.Zn, Electrochemistry.anode(Element.Zn, Element.Cu));
        assertEquals(Element.Cu, Electrochemistry.cathode(Element.Zn, Element.Cu));
        assertTrue(Electrochemistry.cellVoltage(Element.Li, Element.Au).si
                > Electrochemistry.cellVoltage(Element.Zn, Element.Cu).si);
    }

    @Test
    public void testFaraday() {
        ElectricCharge oneFaraday = new ElectricCharge(1, ElectricCharge.Unit.F);
        assertEquals(1, Electrochemistry.molesOfElectrons(oneFaraday).si, 1e-9);

        ElectricCurrent current = new ElectricCurrent(1, ElectricCurrent.Unit.A);
        Duration time = new Duration(96485.3383, Duration.Unit.s);
        AmountOfSubstance hydrogen = Electrochemistry.molesFromCurrent(current, time, 2);
        assertEquals(0.5, hydrogen.si, 1e-6);
    }

    @Test
    public void testElectricalEnergy() {
        ElectricCharge charge = new ElectricCharge(1, ElectricCharge.Unit.C);
        ElectricPotential voltage = new ElectricPotential(2, ElectricPotential.Unit.V);
        Energy energy = Electrochemistry.electricalEnergy(charge, voltage);
        assertEquals(2, energy.si, 1e-9);
    }

    @Test
    public void testUnknownMetal() {
        assertThrows(IllegalArgumentException.class, () -> Electrochemistry.standardPotential(Element.He));
    }
}
