package jquanta.chemistry.stoichiometry;

import jquanta.chemistry.formula.Formula;
import jquanta.chemistry.matter.Sample;
import jquanta.chemistry.quantities.MolarMass;
import jquanta.chemistry.reaction.Reaction;
import org.djunits.quantity.AmountOfSubstance;
import org.djunits.quantity.Mass;

import java.util.ArrayList;
import java.util.List;

/// How much of each substance a reaction uses and makes. This is the arithmetic of moles: mass to moles, moles through the
/// equation, and moles back to mass.
///
/// The reaction must already be balanced. [Reaction#balance()] does that.
public final class Stoichiometry {

    private Stoichiometry() {
    }

    /// How many moles this mass is: n = m / M.
    public static AmountOfSubstance moles(Mass mass, MolarMass molarMass) {
        return molarMass.amountIn(mass);
    }

    /// How many moles this mass of the substance is.
    public static AmountOfSubstance moles(Mass mass, Formula formula) {
        return moles(mass, formula.molarMass());
    }

    /// How heavy this amount of substance is: m = n · M.
    public static Mass mass(AmountOfSubstance amount, MolarMass molarMass) {
        return molarMass.multiply(amount);
    }

    /// How heavy this amount of the substance is.
    public static Mass mass(AmountOfSubstance amount, Formula formula) {
        return mass(amount, formula.molarMass());
    }

    /// How many moles of product you get from this amount of reactant, if nothing else runs out first.
    /// moles of product = moles of reactant · (coefficient of product / coefficient of reactant).
    public static AmountOfSubstance molesOfProduct(Reaction reaction, Formula reactant, AmountOfSubstance amount,
                                                   Formula product) {
        reaction.requireBalanced();
        int from = reaction.reactant(reactant).coefficient();
        int to = reaction.product(product).coefficient();
        return amount.scaleBy((double) to / from);
    }

    /// How heavy the product is that you get from this mass of reactant, if nothing else runs out first.
    public static Mass massOfProduct(Reaction reaction, Formula reactant, Mass reactantMass, Formula product) {
        AmountOfSubstance amount = moles(reactantMass, reactant);
        return mass(molesOfProduct(reaction, reactant, amount, product), product);
    }

    /// The reactant that runs out first. Each sample is compared by how many times the reaction could run with that sample
    /// alone.
    public static Sample limitingReagent(Reaction reaction, List<Sample> samples) {
        reaction.requireBalanced();
        if (samples == null || samples.isEmpty()) {
            throw new IllegalArgumentException("Give at least one sample");
        }
        Sample limiting = samples.getFirst();
        double fewest = runs(reaction, limiting);
        for (int i = 1; i < samples.size(); i++) {
            double possible = runs(reaction, samples.get(i));
            if (possible < fewest) {
                fewest = possible;
                limiting = samples.get(i);
            }
        }
        return limiting;
    }

    /// The one of two samples that runs out first.
    public static Sample limitingReagent(Reaction reaction, Sample first, Sample second) {
        return limitingReagent(reaction, List.of(first, second));
    }

    /// How many moles of product the limiting reagent can make.
    public static AmountOfSubstance theoreticalYield(Reaction reaction, List<Sample> samples, Formula product) {
        Sample limiting = limitingReagent(reaction, samples);
        return molesOfProduct(reaction, limiting.formula(), limiting.amount(), product);
    }

    /// How heavy the product is that the limiting reagent can make.
    public static Mass theoreticalMass(Reaction reaction, List<Sample> samples, Formula product) {
        return mass(theoreticalYield(reaction, samples, product), product);
    }

    /// Which part of the theoretical yield you actually got, as a percentage.
    public static double percentYield(Mass actual, Mass theoretical) {
        if (theoretical.si() <= 0) {
            throw new IllegalArgumentException("The theoretical yield must be more than zero");
        }
        return 100.0 * actual.si() / theoretical.si();
    }

    /// How many times the balanced reaction can run with this sample alone.
    public static double runs(Reaction reaction, Sample sample) {
        reaction.requireBalanced();
        int coefficient = reaction.reactant(sample.formula()).coefficient();
        return sample.amount().si / coefficient;
    }

    /// A list of samples, to give to [#limitingReagent(Reaction, List)].
    public static List<Sample> samples(Sample... samples) {
        return new ArrayList<>(List.of(samples));
    }
}
