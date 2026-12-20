package vanthoff.chemistry.thermochemistry;

import org.djunits.quantity.AmountOfSubstance;
import org.djunits.quantity.Energy;
import org.djunits.quantity.Mass;
import org.djunits.quantity.Temperature;
import org.djunits.quantity.TemperatureDifference;
import org.junit.jupiter.api.Test;
import vanthoff.chemistry.formula.Formula;
import vanthoff.chemistry.quantities.MolarEnergy;
import vanthoff.chemistry.reaction.Reaction;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ThermochemistryTest {

    @Test
    public void testHeatOfWater() {
        // 250 g of water, 15 degrees colder: q = 0.250 * 4186 * 15 = 15697.5 J
        Energy heat = Thermochemistry.heatOfWater(new Mass(250, Mass.Unit.g),
                new TemperatureDifference(15, Temperature.Unit.degC));
        assertEquals(15697.5, heat.si, 1e-6);
        assertEquals(15, Thermochemistry.warming(heat, new Mass(250, Mass.Unit.g),
                vanthoff.chemistry.ChemicalConstants.WATER_SPECIFIC_HEAT).si, 1e-9);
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
}
