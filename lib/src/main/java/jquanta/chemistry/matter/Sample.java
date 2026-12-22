package jquanta.chemistry.matter;

import jquanta.chemistry.formula.Formula;
import jquanta.chemistry.quantities.MolarMass;
import org.djunits.quantity.AmountOfSubstance;
import org.djunits.quantity.Mass;

/// A portion of one substance: a formula together with how much of it you have. You can give the mass or the amount of
/// substance, and the sample can tell you the other one.
public record Sample(Formula formula, AmountOfSubstance amount) {

    /// Checks the formula and the amount.
    /// @throws IllegalArgumentException if the formula is missing, or the amount is missing or negative
    public Sample {
        if (formula == null) {
            throw new IllegalArgumentException("A sample needs a formula");
        }
        if (amount == null || amount.si() < 0) {
            throw new IllegalArgumentException("A sample needs a non-negative amount of substance");
        }
    }

    /// A sample of this many moles.
    public static Sample of(Formula formula, AmountOfSubstance amount) {
        return new Sample(formula, amount);
    }

    /// A sample of this mass. The amount of substance comes from the molar mass: n = m / M.
    public static Sample of(Formula formula, Mass mass) {
        return new Sample(formula, formula.molarMass().amountIn(mass));
    }

    /// A sample of this mass, with the formula as text: `Sample.of("H2O", mass)`.
    public static Sample of(String formula, Mass mass) {
        return of(Formula.of(formula), mass);
    }

    /// How heavy one mole of the substance is.
    public MolarMass molarMass() {
        return formula.molarMass();
    }

    /// How heavy the sample is: m = n · M.
    public Mass mass() {
        return molarMass().multiply(amount);
    }

    /// The two samples together.
    /// @throws IllegalArgumentException if the samples are of different substances
    public Sample plus(Sample other) {
        if (!formula.equals(other.formula)) {
            throw new IllegalArgumentException("You can only add samples of the same substance");
        }
        return new Sample(formula, amount.add(other.amount));
    }
}
