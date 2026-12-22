package jquanta.chemistry.quantities;

import org.djunits.quantity.AmountOfSubstance;
import org.djunits.quantity.Energy;
import org.djunits.quantity.SIQuantity;

/// How much energy belongs to one mole of a reaction or a substance, in kilojoules per mole. Burning methane releases about
/// 890 kJ/mol.
///
/// DJUnits has no type of its own for kJ/mol, so this thin wrapper keeps the unit safe: a molar energy times an amount of
/// substance is an energy.
public record MolarEnergy(SIQuantity quantity) {

    /// Checks that the quantity is an energy per amount of substance.
    /// @throws IllegalArgumentException if the quantity is missing or has another unit
    public MolarEnergy {
        if (quantity == null) {
            throw new IllegalArgumentException("A molar energy needs a quantity");
        }
        quantity.multiply(new AmountOfSubstance(1, AmountOfSubstance.Unit.mol)).as(Energy.Unit.J);
    }

    /// A molar energy in kilojoules per mole, the unit that chemistry books use.
    public static MolarEnergy ofKilojoulesPerMole(double kilojoulesPerMole) {
        return of(new Energy(kilojoulesPerMole, Energy.Unit.kJ));
    }

    /// A molar energy from the energy of one mole.
    public static MolarEnergy of(Energy energyOfOneMole) {
        return new MolarEnergy(energyOfOneMole.divide(new AmountOfSubstance(1, AmountOfSubstance.Unit.mol)));
    }

    /// The energy of this amount of substance: E = ΔH · n.
    public Energy multiply(AmountOfSubstance amount) {
        return quantity.multiply(amount).as(Energy.Unit.J);
    }

    /// How many moles this energy belongs to: n = E / ΔH.
    public AmountOfSubstance amountIn(Energy energy) {
        if (quantity.si() == 0) {
            throw new IllegalArgumentException("A molar energy of zero does not belong to a unique amount");
        }
        return energy.divide(quantity).as(AmountOfSubstance.Unit.mol);
    }

    /// The value in kilojoules per mole.
    public double kilojoulesPerMole() {
        return multiply(new AmountOfSubstance(1, AmountOfSubstance.Unit.mol)).getInUnit(Energy.Unit.kJ);
    }

    @Override
    public String toString() {
        return String.format("%.4g kJ/mol", kilojoulesPerMole());
    }
}
