package jquanta.chemistry.quantities;

import org.djunits.quantity.AmountOfSubstance;
import org.djunits.quantity.Mass;
import org.djunits.quantity.SIQuantity;

/// How heavy one mole of a substance is, in grams per mole. Water is about 18 g/mol, and iron is about 56 g/mol.
///
/// DJUnits has no type of its own for g/mol, so this thin wrapper keeps the unit safe: a molar mass times an amount of
/// substance is a mass, and never a volume or a time.
public record MolarMass(SIQuantity quantity) {

    private static final AmountOfSubstance ONE_MOLE = new AmountOfSubstance(1, AmountOfSubstance.Unit.mol);

    /// Checks that the quantity is a mass per amount of substance.
    /// @throws IllegalArgumentException if the quantity is missing, not more than zero, or has another unit
    public MolarMass {
        if (quantity == null) {
            throw new IllegalArgumentException("A molar mass needs a quantity");
        }
        if (quantity.si() <= 0) {
            throw new IllegalArgumentException("A molar mass must be more than zero, not " + quantity);
        }
        // Throws if this is not a mass per amount of substance
        quantity.multiply(ONE_MOLE).as(Mass.Unit.kg);
    }

    /// A molar mass in grams per mole, the unit that chemistry books use.
    public static MolarMass ofGramsPerMole(double gramsPerMole) {
        // DJUnits writes this SI unit as kg/mol, not g/mol
        return new MolarMass(SIQuantity.of(gramsPerMole / 1000.0, "kg/mol"));
    }

    /// A molar mass from any mass of one mole, for example 18 grams.
    public static MolarMass of(Mass massOfOneMole) {
        return new MolarMass(massOfOneMole.divide(ONE_MOLE));
    }

    /// How heavy this amount of substance is: m = M · n.
    public Mass multiply(AmountOfSubstance amount) {
        return quantity.multiply(amount).as(Mass.Unit.kg);
    }

    /// How many moles this mass is: n = m / M.
    public AmountOfSubstance amountIn(Mass mass) {
        return mass.divide(quantity).as(AmountOfSubstance.Unit.mol);
    }

    /// The value in grams per mole.
    public double gramsPerMole() {
        return multiply(ONE_MOLE).getInUnit(Mass.Unit.g);
    }

    @Override
    public String toString() {
        return String.format("%.4g g/mol", gramsPerMole());
    }
}
