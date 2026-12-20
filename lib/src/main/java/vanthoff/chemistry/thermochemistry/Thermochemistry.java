package vanthoff.chemistry.thermochemistry;

import org.djunits.quantity.AmountOfSubstance;
import org.djunits.quantity.Energy;
import org.djunits.quantity.Mass;
import org.djunits.quantity.SIQuantity;
import org.djunits.quantity.Temperature;
import org.djunits.quantity.TemperatureDifference;
import vanthoff.chemistry.formula.Formula;
import vanthoff.chemistry.quantities.MolarEnergy;
import vanthoff.chemistry.reaction.Reaction;

import java.util.Map;

import static vanthoff.chemistry.ChemicalConstants.WATER_SPECIFIC_HEAT;

/**
 * Heat in chemical reactions, and warming or cooling a pack of water. A negative enthalpy means that the reaction gives
 * heat, like burning. A positive enthalpy means that it takes heat, like dissolving ammonium nitrate in a cold pack.
 */
public final class Thermochemistry {

    private Thermochemistry() {
    }

    /** The energy it takes to make something warmer: q = m * c * dT. */
    public static Energy heat(Mass mass, SIQuantity specificHeat, TemperatureDifference warmer) {
        return mass.multiply(specificHeat).multiply(warmer).as(Energy.Unit.J);
    }

    /** The same formula for liquid water. */
    public static Energy heatOfWater(Mass mass, TemperatureDifference warmer) {
        return heat(mass, WATER_SPECIFIC_HEAT, warmer);
    }

    /** How much warmer something gets from this energy: dT = q / (m * c). */
    public static TemperatureDifference warming(Energy energy, Mass mass, SIQuantity specificHeat) {
        return energy.divide(mass.multiply(specificHeat)).as(Temperature.Unit.degC);
    }

    /** The heat of a reaction for this amount of substance: q = n * dH. */
    public static Energy reactionHeat(AmountOfSubstance amount, MolarEnergy enthalpy) {
        return enthalpy.multiply(amount);
    }

    /**
     * The enthalpy of a reaction from the enthalpies of formation of the substances, in kJ/mol.
     * dH = sum of products minus sum of reactants, each multiplied by its coefficient.
     */
    public static MolarEnergy enthalpyFromFormation(Reaction reaction, Map<Formula, MolarEnergy> formation) {
        reaction.requireBalanced();
        double products = 0;
        double reactants = 0;
        for (Reaction.Term term : reaction.products()) {
            products += term.coefficient() * formationOf(formation, term.formula()).kilojoulesPerMole();
        }
        for (Reaction.Term term : reaction.reactants()) {
            reactants += term.coefficient() * formationOf(formation, term.formula()).kilojoulesPerMole();
        }
        return MolarEnergy.ofKilojoulesPerMole(products - reactants);
    }

    /** How many grams of a salt you need to take up this heat, if dissolving one mole takes this enthalpy. */
    public static Mass massForHeat(Energy heat, Formula salt, MolarEnergy enthalpyOfSolution) {
        if (enthalpyOfSolution.quantity().si() == 0) {
            throw new IllegalArgumentException("A salt with no heat of solution cannot cool anything");
        }
        AmountOfSubstance amount = AmountOfSubstance.ofSi(Math.abs(heat.si() / enthalpyOfSolution.quantity().si()));
        return salt.molarMass().multiply(amount);
    }

    private static MolarEnergy formationOf(Map<Formula, MolarEnergy> formation, Formula formula) {
        MolarEnergy energy = formation.get(formula);
        if (energy == null) {
            throw new IllegalArgumentException("No enthalpy of formation for " + formula);
        }
        return energy;
    }
}
