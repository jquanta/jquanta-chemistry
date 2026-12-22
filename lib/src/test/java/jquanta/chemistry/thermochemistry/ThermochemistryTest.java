package jquanta.chemistry.thermochemistry;

import jquanta.chemistry.formula.Formula;
import jquanta.chemistry.quantities.MolarEnergy;
import jquanta.chemistry.reaction.Reaction;
import org.djunits.quantity.AmountOfSubstance;
import org.djunits.quantity.Energy;
import org.djunits.quantity.Mass;
import org.djunits.quantity.Temperature;
import org.djunits.quantity.TemperatureDifference;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ThermochemistryTest {

    @Test
    public void testHeatOfWater() {
        // 250 g of water, 15 degrees colder: q = 0.250 * 4186 * 15 = 15697.5 J
        Energy heat = Thermochemistry.heatOfWater(new Mass(250, Mass.Unit.g),
                new TemperatureDifference(15, Temperature.Unit.degC));
        assertEquals(15697.5, heat.si, 1e-6);
        assertEquals(15, Thermochemistry.warming(heat, new Mass(250, Mass.Unit.g),
                jquanta.chemistry.ChemicalConstants.WATER_SPECIFIC_HEAT).si, 1e-9);
    }

    @Test
    public void testReactionHeat() {
        Energy heat = Thermochemistry.reactionHeat(new AmountOfSubstance(2, AmountOfSubstance.Unit.mol),
                MolarEnergy.ofKilojoulesPerMole(-890));
        assertEquals(-1780, heat.getInUnit(Energy.Unit.kJ), 1e-9);
    }

    @Test
    public void testEnthalpyFromFormation() {
        Reaction burning = Reaction.parse("CH4 + 2 O2 -> CO2 + 2 H2O");
        Map<Formula, MolarEnergy> formation = Map.of(
                Formula.of("CH4"), MolarEnergy.ofKilojoulesPerMole(-74.8),
                Formula.of("O2"), MolarEnergy.ofKilojoulesPerMole(0),
                Formula.of("CO2"), MolarEnergy.ofKilojoulesPerMole(-393.5),
                Formula.of("H2O"), MolarEnergy.ofKilojoulesPerMole(-285.8)
        );
        // -393.5 + 2*(-285.8) - (-74.8) = -890.3
        assertEquals(-890.3, Thermochemistry.enthalpyFromFormation(burning, formation).kilojoulesPerMole(), 0.05);
    }

    @Test
    public void testColdPack() {
        Energy needed = Thermochemistry.heatOfWater(new Mass(250, Mass.Unit.g),
                new TemperatureDifference(15, Temperature.Unit.degC));
        Mass salt = Thermochemistry.massForHeat(needed, Formula.of("NH4NO3"), MolarEnergy.ofKilojoulesPerMole(25.7));
        assertEquals(48.9, salt.getInUnit(Mass.Unit.g), 0.2);
    }

    @Test
    public void testImpossibleHeat() {
        Energy heat = new Energy(1, Energy.Unit.kJ);
        assertThrows(IllegalArgumentException.class,
                () -> Thermochemistry.massForHeat(heat, Formula.of("NaCl"), MolarEnergy.ofKilojoulesPerMole(0)));

        // Without the enthalpy of formation of water, we cannot compute the reaction
        Reaction burning = Reaction.parse("2 H2 + O2 -> 2 H2O");
        Map<Formula, MolarEnergy> formation = Map.of(
                Formula.of("H2"), MolarEnergy.ofKilojoulesPerMole(0),
                Formula.of("O2"), MolarEnergy.ofKilojoulesPerMole(0));
        assertThrows(IllegalArgumentException.class, () -> Thermochemistry.enthalpyFromFormation(burning, formation));
    }
}
