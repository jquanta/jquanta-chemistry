package vanthoff.chemistry.stoichiometry;

import org.djunits.quantity.AmountOfSubstance;
import org.djunits.quantity.Mass;
import org.junit.jupiter.api.Test;
import vanthoff.chemistry.formula.Formula;
import vanthoff.chemistry.matter.Sample;
import vanthoff.chemistry.reaction.Reaction;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class StoichiometryTest {

    @Test
    public void testMolesAndMass() {
        Formula water = Formula.of("H2O");
        AmountOfSubstance moles = Stoichiometry.moles(new Mass(18.015, Mass.Unit.g), water);
        assertEquals(1, moles.si, 1e-9);
        assertEquals(36.03, Stoichiometry.mass(moles.scaleBy(2), water).getInUnit(Mass.Unit.g), 1e-9);
    }

    @Test
    public void testPetrolToCarbonDioxide() {
        // 2 C8H18 + 25 O2 -> 16 CO2 + 18 H2O. 114.23 g octane makes 8 * 44.009 g CO2
        Reaction burning = Reaction.unbalanced("C8H18 + O2", "CO2 + H2O").balance();
        Formula octane = Formula.of("C8H18");
        Formula carbonDioxide = Formula.of("CO2");
        Mass petrol = Stoichiometry.mass(new AmountOfSubstance(1, AmountOfSubstance.Unit.mol), octane);
        Mass exhaust = Stoichiometry.massOfProduct(burning, octane, petrol, carbonDioxide);
        assertEquals(8 * carbonDioxide.molarMass().gramsPerMole(), exhaust.getInUnit(Mass.Unit.g), 1e-6);
    }

    @Test
    public void testLimitingReagentAndYield() {
        Reaction water = Reaction.unbalanced("H2 + O2", "H2O").balance();
        Sample hydrogen = Sample.of(Formula.of("H2"), new AmountOfSubstance(2, AmountOfSubstance.Unit.mol));
        Sample oxygen = Sample.of(Formula.of("O2"), new AmountOfSubstance(2, AmountOfSubstance.Unit.mol));

        assertEquals(hydrogen, Stoichiometry.limitingReagent(water, hydrogen, oxygen));
        AmountOfSubstance yield = Stoichiometry.theoreticalYield(water, List.of(hydrogen, oxygen), Formula.of("H2O"));
        assertEquals(2, yield.si, 1e-9);
        assertEquals(50, Stoichiometry.percentYield(new Mass(18.015, Mass.Unit.g), new Mass(36.03, Mass.Unit.g)), 1e-9);
    }
}
