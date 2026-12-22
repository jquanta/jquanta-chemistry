package jquanta.chemistry.stoichiometry;

import jquanta.chemistry.formula.Formula;
import jquanta.chemistry.matter.Sample;
import jquanta.chemistry.reaction.Reaction;
import org.djunits.quantity.AmountOfSubstance;
import org.djunits.quantity.Mass;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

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

    @Test
    public void testLimitingReagentIsNotTheFirstSample() {
        // 2 H2 + O2 -> 2 H2O. 2 moles of oxygen could run the reaction twice, 2 moles of hydrogen only once.
        Reaction water = Reaction.unbalanced("H2 + O2", "H2O").balance();
        Sample oxygen = Sample.of(Formula.of("O2"), new AmountOfSubstance(2, AmountOfSubstance.Unit.mol));
        Sample hydrogen = Sample.of(Formula.of("H2"), new AmountOfSubstance(2, AmountOfSubstance.Unit.mol));

        assertEquals(2, Stoichiometry.runs(water, oxygen), 1e-12);
        assertEquals(1, Stoichiometry.runs(water, hydrogen), 1e-12);
        assertEquals(hydrogen, Stoichiometry.limitingReagent(water, oxygen, hydrogen));
        // 2 moles of water is 36.03 g
        Mass most = Stoichiometry.theoreticalMass(water, Stoichiometry.samples(oxygen, hydrogen), Formula.of("H2O"));
        assertEquals(36.03, most.getInUnit(Mass.Unit.g), 1e-9);
    }

    @Test
    public void testSamplesCanGrow() {
        List<Sample> samples = Stoichiometry.samples(Sample.of("H2", new Mass(2.016, Mass.Unit.g)));
        samples.add(Sample.of("O2", new Mass(31.998, Mass.Unit.g)));
        assertEquals(2, samples.size());
    }

    @Test
    public void testImpossibleQuestions() {
        Reaction water = Reaction.unbalanced("H2 + O2", "H2O").balance();
        assertThrows(IllegalArgumentException.class, () -> Stoichiometry.limitingReagent(water, List.of()));
        assertThrows(IllegalArgumentException.class, () -> Stoichiometry.limitingReagent(water, null));
        assertThrows(IllegalArgumentException.class,
                () -> Stoichiometry.percentYield(new Mass(1, Mass.Unit.g), Mass.ZERO));
        // The reaction must be balanced first
        Reaction notBalanced = Reaction.unbalanced("H2 + O2", "H2O");
        Sample hydrogen = Sample.of("H2", new Mass(2.016, Mass.Unit.g));
        assertThrows(IllegalStateException.class, () -> Stoichiometry.runs(notBalanced, hydrogen));
    }
}
