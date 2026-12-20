package vanthoff.chemistry.matter;

import org.djunits.quantity.AmountOfSubstance;
import org.djunits.quantity.Mass;
import vanthoff.chemistry.formula.Formula;
import vanthoff.chemistry.quantities.MolarMass;

/**
 * A portion of one substance: a formula together with how much of it you have. You can give the mass or the amount of
 * substance, and the sample can tell you the other one.
 */
public record Sample(Formula formula, AmountOfSubstance amount) {

    public Sample {
        if (formula == null) {
            throw new IllegalArgumentException("A sample needs a formula");
        }
        if (amount == null || amount.si() < 0) {
            throw new IllegalArgumentException("A sample needs a non-negative amount of substance");
        }
    }

    public static Sample of(Formula formula, AmountOfSubstance amount) {
        return new Sample(formula, amount);
    }

    public static Sample of(Formula formula, Mass mass) {
        return new Sample(formula, formula.molarMass().amountIn(mass));
    }

    public static Sample of(String formula, Mass mass) {
        return of(Formula.of(formula), mass);
    }

    public MolarMass molarMass() {
        return formula.molarMass();
    }

    public Mass mass() {
        return molarMass().multiply(amount);
    }

    public Sample plus(Sample other) {
        if (!formula.equals(other.formula)) {
            throw new IllegalArgumentException("You can only add samples of the same substance");
        }
        return new Sample(formula, amount.add(other.amount));
    }
}
