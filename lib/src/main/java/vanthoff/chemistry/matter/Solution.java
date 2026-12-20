package vanthoff.chemistry.matter;

import org.djunits.quantity.AmountOfSubstance;
import org.djunits.quantity.Mass;
import org.djunits.quantity.Volume;
import vanthoff.chemistry.formula.Formula;
import vanthoff.chemistry.quantities.Concentration;

/**
 * A substance dissolved in a liquid. The volume is the volume of the whole solution, not of the solvent alone.
 */
public record Solution(Formula solute, Concentration concentration, Volume volume) {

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

    public static Solution of(Formula solute, Concentration concentration, Volume volume) {
        return new Solution(solute, concentration, volume);
    }

    public static Solution of(String solute, Concentration concentration, Volume volume) {
        return of(Formula.of(solute), concentration, volume);
    }

    public static Solution of(Formula solute, AmountOfSubstance amount, Volume volume) {
        return new Solution(solute, Concentration.of(amount, volume), volume);
    }

    public static Solution of(Formula solute, Mass mass, Volume volume) {
        return of(solute, solute.molarMass().amountIn(mass), volume);
    }

    public AmountOfSubstance amount() {
        return concentration.multiply(volume);
    }

    public Mass mass() {
        return solute.molarMass().multiply(amount());
    }

    public Sample sample() {
        return new Sample(solute, amount());
    }

    /** The same amount of solute, in a new volume. This is dilution: c1 V1 = c2 V2. */
    public Solution dilutedTo(Volume newVolume) {
        return of(solute, amount(), newVolume);
    }
}
