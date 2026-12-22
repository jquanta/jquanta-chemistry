package jquanta.chemistry.electrochemistry;

import jquanta.chemistry.elements.Element;
import org.djunits.quantity.AmountOfSubstance;
import org.djunits.quantity.Duration;
import org.djunits.quantity.ElectricCharge;
import org.djunits.quantity.ElectricCurrent;
import org.djunits.quantity.ElectricPotential;
import org.djunits.quantity.Energy;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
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

    @Test
    public void testOrderOfTheMetalsDoesNotMatter() {
        // Copper and zinc give the same cell as zinc and copper: zinc is still the minus pole
        assertEquals(1.10, Electrochemistry.cellVoltage(Element.Cu, Element.Zn).si, 1e-9);
        assertEquals(Element.Zn, Electrochemistry.anode(Element.Cu, Element.Zn));
        assertEquals(Element.Cu, Electrochemistry.cathode(Element.Cu, Element.Zn));
        // Magnesium and silver: 0.80 - (-2.37) = 3.17 V
        assertEquals(3.17, Electrochemistry.cellVoltage(Element.Ag, Element.Mg).si, 1e-9);
    }

    @Test
    public void testWhichMetalsHaveAPotential() {
        assertTrue(Electrochemistry.hasPotential(Element.Zn));
        assertFalse(Electrochemistry.hasPotential(Element.He));
        assertEquals(-0.76, Electrochemistry.standardPotential(Element.Zn).si, 1e-9);
    }

    @Test
    public void testEnergyToSplitWater() {
        // Each water molecule needs 2 electrons at 1.23 V. For one mole of water: 2 * 96485 * 1.23 = 237 kJ.
        // That is the Gibbs energy of formation of water, 237.1 kJ/mol.
        Energy energy = Electrochemistry.energyForElectrons(new AmountOfSubstance(2, AmountOfSubstance.Unit.mol),
                new ElectricPotential(1.23, ElectricPotential.Unit.V));
        assertEquals(237.1, energy.getInUnit(Energy.Unit.kJ), 0.5);
    }

    @Test
    public void testCopperPlating() {
        // Copper needs 2 electrons per atom. One faraday of charge plates half a mole, which is 31.8 g of copper.
        ElectricCharge oneFaraday = new ElectricCharge(1, ElectricCharge.Unit.F);
        AmountOfSubstance copper = Electrochemistry.molesFromCharge(oneFaraday, 2);
        assertEquals(0.5, copper.si, 1e-9);
        assertEquals(31.77, copper.si * Element.Cu.atomicWeight(), 0.01);
        assertThrows(IllegalArgumentException.class, () -> Electrochemistry.molesFromCharge(oneFaraday, 0));
    }
}
