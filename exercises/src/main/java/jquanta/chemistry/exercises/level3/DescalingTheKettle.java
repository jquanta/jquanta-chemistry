package jquanta.chemistry.exercises.level3;

import jquanta.chemistry.formula.Compound;
import jquanta.chemistry.formula.Formula;
import jquanta.chemistry.gases.GasLaws;
import jquanta.chemistry.quantities.Concentration;
import jquanta.chemistry.reaction.Reaction;
import jquanta.chemistry.stoichiometry.Stoichiometry;
import org.djunits.quantity.AmountOfSubstance;
import org.djunits.quantity.Mass;
import org.djunits.quantity.Pressure;
import org.djunits.quantity.Temperature;
import org.djunits.quantity.Volume;

/**
 * Solution of the exercise in exercises/docs/level-3/2_descaling_the_kettle.
 */
public class DescalingTheKettle {

    public static final Mass LIMESCALE = new Mass(5.0, Mass.Unit.g);
    public static final Concentration VINEGAR = Concentration.ofMolesPerLiter(0.83);
    public static final Temperature ROOM = new Temperature(20, Temperature.Unit.degC);

    public static void main(String[] args) {
        System.out.println(balanced());
        System.out.println("Vinegar: " + vinegarNeeded());
        System.out.println("CO2: " + carbonDioxideVolume());
    }

    public static Reaction balanced() {
        return Reaction.unbalanced("CaCO3 + CH3COOH", "Ca(CH3COO)2 + H2O + CO2").balance();
    }

    public static AmountOfSubstance limescaleAmount() {
        return Stoichiometry.moles(LIMESCALE, Compound.CHALK.formula());
    }

    public static Volume vinegarNeeded() {
        AmountOfSubstance acid = limescaleAmount().scaleBy(2);
        return VINEGAR.volumeFor(acid);
    }

    public static Volume carbonDioxideVolume() {
        AmountOfSubstance gas = Stoichiometry.molesOfProduct(balanced(), Compound.CHALK.formula(),
                limescaleAmount(), Formula.of("CO2"));
        return GasLaws.volume(gas, new Pressure(1, Pressure.Unit.atm), ROOM);
    }
}
