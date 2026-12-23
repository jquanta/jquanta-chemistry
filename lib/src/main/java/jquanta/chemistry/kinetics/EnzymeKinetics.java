package jquanta.chemistry.kinetics;

import jquanta.chemistry.quantities.Concentration;
import org.djunits.quantity.AmountOfSubstance;
import org.djunits.quantity.CatalyticActivity;
import org.djunits.quantity.Duration;
import org.djunits.quantity.Volume;

/// How fast an enzyme works. An enzyme is a catalyst: it makes a reaction go faster, and is not used up itself. The
/// substance that it changes is its substrate.
///
/// The catalytic activity says how many moles of substrate the enzyme converts per second. Its SI unit is the katal:
/// 1 kat = 1 mol/s. DJUnits has it as [CatalyticActivity]. Enzyme sellers often use the enzyme unit instead:
/// 1 U = 1 µmol/min, so 1 U is 16.67 nkat. An activity is only true for the conditions in which it was measured, such
/// as the temperature, the pH and the substrate.
///
/// The formulas follow Michaelis and Menten: an enzyme works at full speed when there is a lot of substrate, and slows
/// down when the substrate runs out. See
/// [Michaelis-Menten kinetics](https://en.wikipedia.org/wiki/Michaelis%E2%80%93Menten_kinetics).
public final class EnzymeKinetics {

    private EnzymeKinetics() {
    }

    /// How fast the enzyme works at this concentration of substrate: v = Vmax · [S] / (Km + [S]).
    ///
    /// Vmax is the activity at full speed, with a lot of substrate. Km, the Michaelis constant, is the concentration at
    /// which the enzyme works at half of its full speed.
    /// @throws IllegalArgumentException if the full speed is negative, or both concentrations are zero
    public static CatalyticActivity michaelisMenten(CatalyticActivity fullSpeed, Concentration substrate,
            Concentration michaelisConstant) {
        if (fullSpeed.si() < 0) {
            throw new IllegalArgumentException("An enzyme cannot work backwards: " + fullSpeed);
        }
        double s = substrate.molesPerLiter();
        double km = michaelisConstant.molesPerLiter();
        if (s + km == 0) {
            throw new IllegalArgumentException("The substrate and the Michaelis constant cannot both be zero");
        }
        return fullSpeed.scaleBy(s / (km + s));
    }

    /// How long the enzyme needs to bring the substrate in this volume from one amount down to a smaller one, with
    /// Michaelis and Menten: t = (Km · V · ln(n₀ / n) + (n₀ − n)) / Vmax.
    ///
    /// The second part, (n₀ − n) / Vmax, is the time at full speed. The first part is the extra time, because the
    /// enzyme slows down when the substrate runs out.
    /// @throws IllegalArgumentException if the end is not between zero and the start, or the full speed is not
    ///     more than zero
    public static Duration timeToConvert(AmountOfSubstance start, AmountOfSubstance end, Volume volume,
            CatalyticActivity fullSpeed, Concentration michaelisConstant) {
        if (end.si() <= 0 || end.si() > start.si()) {
            throw new IllegalArgumentException("The end must be more than zero, and not more than the start: " + end);
        }
        if (fullSpeed.si() <= 0) {
            throw new IllegalArgumentException("An enzyme without activity never finishes: " + fullSpeed);
        }
        AmountOfSubstance slowingDown = michaelisConstant.multiply(volume).scaleBy(Math.log(start.si() / end.si()));
        return slowingDown.add(start.subtract(end)).divide(fullSpeed);
    }
}
