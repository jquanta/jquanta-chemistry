package jquanta.chemistry.quantities;

import org.djunits.quantity.Dimensionless;
import org.djunits.unit.Unitless;

/// How acidic or basic a solution is. Pure water has pH 7, lemon juice about 2, and household ammonia about 11.
///
/// pH has no unit. It is the negative logarithm of the hydrogen-ion concentration in moles per liter:
/// pH = −log₁₀[H⁺].
public record Ph(double value) {

    /// Checks that the pH is a real number.
    /// @throws IllegalArgumentException if the value is NaN or infinite
    public Ph {
        if (Double.isNaN(value) || Double.isInfinite(value)) {
            throw new IllegalArgumentException("A pH must be a real number, not " + value);
        }
    }

    /// The pH of a solution with this hydrogen-ion concentration.
    public static Ph ofHydrogenIonConcentration(Concentration hydrogenIons) {
        double molesPerLiter = hydrogenIons.molesPerLiter();
        if (molesPerLiter <= 0) {
            throw new IllegalArgumentException("The hydrogen-ion concentration must be more than zero");
        }
        return new Ph(-Math.log10(molesPerLiter));
    }

    /// The pH that belongs to this pOH: pH + pOH = 14 in water at 25 degrees Celsius.
    public static Ph ofPoh(double poh) {
        return new Ph(14.0 - poh);
    }

    /// The hydrogen-ion concentration that belongs to this pH: [H⁺] = 10<sup>−pH</sup> mol/L.
    public Concentration hydrogenIonConcentration() {
        return Concentration.ofMolesPerLiter(Math.pow(10, -value));
    }

    /// The pOH that belongs to this pH: pOH = 14 − pH, in water at 25 degrees Celsius.
    public double poh() {
        return 14.0 - value;
    }

    /// True if the pH is below 7.
    public boolean isAcidic() {
        return value < 7;
    }

    /// True if the pH is 7.
    public boolean isNeutral() {
        return Math.abs(value - 7) < 1e-9;
    }

    /// True if the pH is above 7.
    public boolean isBasic() {
        return value > 7;
    }

    /// So that SimpleChart can plot a pH as a number without a unit.
    public Dimensionless asDimensionless() {
        return new Dimensionless(value, Unitless.BASE);
    }

    @Override
    public String toString() {
        return String.format("pH %.2f", value);
    }
}
