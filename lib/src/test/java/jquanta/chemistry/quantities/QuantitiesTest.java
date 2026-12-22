package jquanta.chemistry.quantities;

import org.djunits.quantity.AmountOfSubstance;
import org.djunits.quantity.Energy;
import org.djunits.quantity.Mass;
import org.djunits.quantity.SIQuantity;
import org.djunits.quantity.Volume;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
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

    @Test
    public void testMolarEnergyGivesTheAmountForAnEnergy() {
        // Burning methane gives 890 kJ/mol, so 1780 kJ of heat comes from 2 moles
        MolarEnergy burning = MolarEnergy.ofKilojoulesPerMole(890);
        assertEquals(2, burning.amountIn(new Energy(1780, Energy.Unit.kJ)).si, 1e-9);
        assertEquals(890, MolarEnergy.of(new Energy(890, Energy.Unit.kJ)).kilojoulesPerMole(), 1e-9);
    }

    @Test
    public void testPhOfWaterAndAmmonia() {
        // Pure water: pH 7, pOH 7, and 1e-7 mol/L of hydrogen ions
        Ph water = new Ph(7);
        assertEquals(7, water.poh(), 1e-12);
        assertEquals(1e-7, water.hydrogenIonConcentration().molesPerLiter(), 1e-19);
        assertFalse(water.isAcidic());
        assertFalse(water.isBasic());

        // Household ammonia: about pH 11, which is pOH 3
        Ph ammonia = new Ph(11);
        assertEquals(3, ammonia.poh(), 1e-12);
        assertFalse(ammonia.isAcidic());
        assertFalse(ammonia.isNeutral());
        assertTrue(ammonia.isBasic());
        assertEquals(11, ammonia.asDimensionless().si(), 1e-12);
    }

    @Test
    public void testTextShowsTheNumber() {
        // The exact layout of the text may change, but the number and the unit must be in it
        assertTrue(MolarMass.ofGramsPerMole(18.02).toString().contains("18.02"));
        assertTrue(MolarMass.ofGramsPerMole(18.02).toString().contains("g/mol"));
        assertTrue(Concentration.ofMolesPerLiter(0.25).toString().contains("0.25"));
        assertTrue(Concentration.ofMolesPerLiter(0.25).toString().contains("mol/L"));
        assertTrue(MolarEnergy.ofKilojoulesPerMole(-890).toString().contains("-890"));
        assertTrue(MolarEnergy.ofKilojoulesPerMole(-890).toString().contains("kJ/mol"));
        assertTrue(new Ph(2.5).toString().contains("2.5"));
    }

    @Test
    public void testMissingQuantities() {
        assertThrows(IllegalArgumentException.class, () -> new MolarMass(null));
        assertThrows(IllegalArgumentException.class, () -> new Concentration(null));
        assertThrows(IllegalArgumentException.class, () -> new MolarEnergy(null));
    }

    @Test
    public void testQuantitiesWithTheWrongUnit() {
        // A mass is not a mass per mole, and a volume is not an amount per volume
        assertThrows(IllegalArgumentException.class, () -> new MolarMass(SIQuantity.of(1, "kg")));
        assertThrows(IllegalArgumentException.class, () -> new Concentration(SIQuantity.of(1, "m3")));
        assertThrows(IllegalArgumentException.class, () -> new MolarEnergy(SIQuantity.of(1, "kg")));
    }

    @Test
    public void testDivideByZero() {
        AmountOfSubstance oneMole = new AmountOfSubstance(1, AmountOfSubstance.Unit.mol);
        assertThrows(IllegalArgumentException.class, () -> Concentration.of(oneMole, Volume.ZERO));
        assertThrows(IllegalArgumentException.class, () -> Concentration.ofMolesPerLiter(0).volumeFor(oneMole));
        assertThrows(IllegalArgumentException.class,
                () -> MolarEnergy.ofKilojoulesPerMole(0).amountIn(new Energy(1, Energy.Unit.kJ)));
    }

    @Test
    public void testPhMustBeARealNumber() {
        assertThrows(IllegalArgumentException.class, () -> new Ph(Double.NaN));
        assertThrows(IllegalArgumentException.class, () -> new Ph(Double.POSITIVE_INFINITY));
    }
}
