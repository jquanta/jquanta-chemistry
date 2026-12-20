package vanthoff.chemistry.quantities;

import org.djunits.quantity.AmountOfSubstance;
import org.djunits.quantity.Energy;
import org.djunits.quantity.Mass;
import org.djunits.quantity.Volume;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class QuantitiesTest {

    @Test
    public void testMolarMassTurnsMolesIntoMass() {
        MolarMass water = MolarMass.ofGramsPerMole(18.015);
        Mass mass = water.multiply(new AmountOfSubstance(2, AmountOfSubstance.Unit.mol));

        assertEquals(36.03, mass.getInUnit(Mass.Unit.g), 1e-9);
        assertEquals(2, water.amountIn(mass).si, 1e-9);
        assertEquals(18.015, MolarMass.of(new Mass(18.015, Mass.Unit.g)).gramsPerMole(), 1e-9);
    }

    @Test
    public void testConcentrationTurnsVolumeIntoMoles() {
        Concentration salt = Concentration.ofMolesPerLiter(0.10);
        AmountOfSubstance amount = salt.multiply(new Volume(250, Volume.Unit.L).scaleBy(0.001));

        assertEquals(0.025, amount.si, 1e-12);
        assertEquals(0.10, Concentration.of(amount, new Volume(0.25, Volume.Unit.L)).molesPerLiter(), 1e-12);
        assertEquals(0.25, salt.volumeFor(amount).getInUnit(Volume.Unit.L), 1e-9);
    }

    @Test
    public void testMolarEnergyTurnsMolesIntoEnergy() {
        MolarEnergy burning = MolarEnergy.ofKilojoulesPerMole(-890);
        Energy energy = burning.multiply(new AmountOfSubstance(2, AmountOfSubstance.Unit.mol));

        assertEquals(-1780, energy.getInUnit(Energy.Unit.kJ), 1e-9);
        assertEquals(-890, burning.kilojoulesPerMole(), 1e-9);
    }

    @Test
    public void testPh() {
        Ph acid = Ph.ofHydrogenIonConcentration(Concentration.ofMolesPerLiter(0.001));
        assertEquals(3, acid.value(), 1e-12);
        assertTrue(acid.isAcidic());
        assertEquals(0.001, acid.hydrogenIonConcentration().molesPerLiter(), 1e-12);
        assertEquals(11, Ph.ofPoh(3).value(), 1e-12);
        assertTrue(new Ph(7).isNeutral());
        assertTrue(new Ph(10).isBasic());
    }

    @Test
    public void testImpossibleQuantities() {
        assertThrows(IllegalArgumentException.class, () -> MolarMass.ofGramsPerMole(0));
        assertThrows(IllegalArgumentException.class, () -> Concentration.ofMolesPerLiter(-1));
        assertThrows(IllegalArgumentException.class,
                () -> Ph.ofHydrogenIonConcentration(Concentration.ofMolesPerLiter(0)));
    }
}
