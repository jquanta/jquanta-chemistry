package jquanta.chemistry.solutions;

import jquanta.chemistry.quantities.Concentration;
import jquanta.chemistry.quantities.Ph;
import org.djunits.quantity.AmountOfSubstance;
import org.djunits.quantity.Volume;

/// Diluting, acids, bases and titrations. These formulas are for strong acids and strong bases in water, at 25 degrees
/// Celsius, where pH + pOH = 14.
///
/// A weak acid such as vinegar does not give away all of its hydrogen ions, so these pH formulas would be too low for it.
public final class Solutions {

    private Solutions() {
    }

    /// The concentration after diluting: c₂ = c₁ · V₁ / V₂.
    public static Concentration diluted(Concentration start, Volume startVolume, Volume endVolume) {
        if (endVolume.si() <= 0) {
            throw new IllegalArgumentException("The new volume must be more than zero");
        }
        return Concentration.of(start.multiply(startVolume), endVolume);
    }

    /// How much water you must end up with, to reach a weaker concentration: V₂ = c₁ · V₁ / c₂.
    public static Volume volumeAfterDilution(Concentration start, Volume startVolume, Concentration end) {
        if (end.molesPerLiter() <= 0) {
            throw new IllegalArgumentException("The final concentration must be more than zero");
        }
        return start.multiply(startVolume).divide(end.quantity()).as(Volume.Unit.m3);
    }

    /// pH of a strong acid that gives one hydrogen ion per formula unit, such as HCl.
    public static Ph phOfStrongAcid(Concentration acid) {
        return Ph.ofHydrogenIonConcentration(acid);
    }

    /// pH of a strong base that gives one hydroxide ion per formula unit, such as NaOH.
    public static Ph phOfStrongBase(Concentration base) {
        if (base.molesPerLiter() <= 0) {
            throw new IllegalArgumentException("The concentration of the base must be more than zero");
        }
        return Ph.ofPoh(-Math.log10(base.molesPerLiter()));
    }

    /// pH after adding a strong base to a strong acid, both with one H⁺ or OH⁻ per formula unit.
    /// Before the equivalence point the leftover acid decides, after it the leftover base, and at the point the pH is 7.
    public static Ph titrationPh(Concentration acid, Volume acidVolume, Concentration base, Volume baseAdded) {
        AmountOfSubstance hydrogen = acid.multiply(acidVolume);
        AmountOfSubstance hydroxide = base.multiply(baseAdded);
        Volume total = acidVolume.add(baseAdded);
        double leftover = hydrogen.si - hydroxide.si;
        if (Math.abs(leftover) < 1e-15) {
            return new Ph(7);
        }
        if (leftover > 0) {
            return Ph.ofHydrogenIonConcentration(Concentration.of(
                    AmountOfSubstance.ofSi(leftover), total));
        }
        Concentration hydroxideLeft = Concentration.of(AmountOfSubstance.ofSi(-leftover), total);
        return phOfStrongBase(hydroxideLeft);
    }

    /// How much base you need to neutralize this acid: volume of base = concentration of acid · volume of acid / concentration of base.
    public static Volume equivalenceVolume(Concentration acid, Volume acidVolume, Concentration base) {
        return volumeAfterDilution(acid, acidVolume, base);
    }
}
