package jquanta.chemistry.matter;

import jquanta.chemistry.formula.Formula;
import jquanta.chemistry.quantities.Concentration;
import org.djunits.quantity.AmountOfSubstance;
import org.djunits.quantity.Mass;
import org.djunits.quantity.Volume;

/// A substance dissolved in a liquid. The volume is the volume of the whole solution, not of the solvent alone.
public record Solution(Formula solute, Concentration concentration, Volume volume) {

    /// Checks the parts of the solution.
    /// @throws IllegalArgumentException if a part is missing, or the volume is not more than zero
    public Solution {
        if (solute == null) {
            throw new IllegalArgumentException("A solution needs a solute");
        }
        if (concentration == null) {
            throw new IllegalArgumentException("A solution needs a concentration");
        }
        if (volume == null || volume.si() <= 0) {
            throw new IllegalArgumentException("A solution needs a volume greater than zero");
        }
    }

    /// A solution with this concentration and volume.
    public static Solution of(Formula solute, Concentration concentration, Volume volume) {
        return new Solution(solute, concentration, volume);
    }

    /// A solution with this concentration and volume, with the formula as text.
    public static Solution of(String solute, Concentration concentration, Volume volume) {
        return of(Formula.of(solute), concentration, volume);
    }

    /// A solution of this many moles in this volume: c = n / V.
    public static Solution of(Formula solute, AmountOfSubstance amount, Volume volume) {
        return new Solution(solute, Concentration.of(amount, volume), volume);
    }

    /// A solution of this mass of solute in this volume. The moles come from the molar mass.
    public static Solution of(Formula solute, Mass mass, Volume volume) {
        return of(solute, solute.molarMass().amountIn(mass), volume);
    }

    /// How many moles of solute: n = c · V.
    public AmountOfSubstance amount() {
        return concentration.multiply(volume);
    }

    /// How heavy the solute is: m = n · M.
    public Mass mass() {
        return solute.molarMass().multiply(amount());
    }

    /// The solute as a [Sample], for example for [jquanta.chemistry.stoichiometry.Stoichiometry].
    public Sample sample() {
        return new Sample(solute, amount());
    }

    /// The same amount of solute, in a new volume. This is dilution: c₁ · V₁ = c₂ · V₂.
    public Solution dilutedTo(Volume newVolume) {
        return of(solute, amount(), newVolume);
    }
}
