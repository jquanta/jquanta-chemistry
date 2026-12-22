package jquanta.chemistry.quantities;

import org.djunits.quantity.AmountOfSubstance;
import org.djunits.quantity.SIQuantity;
import org.djunits.quantity.Volume;

/// How many moles of a substance sit in one liter of solution. Chemists call this the molarity, and write 0.10 mol/L.
///
/// DJUnits has no type of its own for mol/L, so this thin wrapper keeps the unit safe: a concentration times a volume is an
/// amount of substance.
public record Concentration(SIQuantity quantity) {

    /// Checks that the quantity is an amount of substance per volume.
    /// @throws IllegalArgumentException if the quantity is missing, negative, or has another unit
    public Concentration {
        if (quantity == null) {
            throw new IllegalArgumentException("A concentration needs a quantity");
        }
        if (quantity.si() < 0) {
            throw new IllegalArgumentException("A concentration cannot be negative: " + quantity);
        }
        quantity.multiply(new Volume(1, Volume.Unit.L)).as(AmountOfSubstance.Unit.mol);
    }

    /// A concentration in moles per liter, the unit that chemistry books use.
    public static Concentration ofMolesPerLiter(double molesPerLiter) {
        return of(new AmountOfSubstance(molesPerLiter, AmountOfSubstance.Unit.mol), new Volume(1, Volume.Unit.L));
    }

    /// The concentration of this amount of substance in this volume: c = n / V.
    public static Concentration of(AmountOfSubstance amount, Volume volume) {
        if (volume.si() <= 0) {
            throw new IllegalArgumentException("The volume must be more than zero");
        }
        return new Concentration(amount.divide(volume));
    }

    /// How many moles sit in this volume: n = c · V.
    public AmountOfSubstance multiply(Volume volume) {
        return quantity.multiply(volume).as(AmountOfSubstance.Unit.mol);
    }

    /// How much volume holds this amount of substance: V = n / c.
    public Volume volumeFor(AmountOfSubstance amount) {
        if (quantity.si() == 0) {
            throw new IllegalArgumentException("A concentration of zero has no volume that holds a substance");
        }
        return amount.divide(quantity).as(Volume.Unit.m3);
    }

    /// The value in moles per liter.
    public double molesPerLiter() {
        return multiply(new Volume(1, Volume.Unit.L)).getInUnit(AmountOfSubstance.Unit.mol);
    }

    @Override
    public String toString() {
        return String.format("%.4g mol/L", molesPerLiter());
    }
}
