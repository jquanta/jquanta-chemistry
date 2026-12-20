package vanthoff.exercises.solutions.level2;

import org.djunits.quantity.Energy;
import org.djunits.quantity.Mass;
import org.djunits.quantity.Temperature;
import org.djunits.quantity.TemperatureDifference;
import org.djunits.quantity.Volume;
import vanthoff.chemistry.formula.Formula;
import vanthoff.chemistry.quantities.MolarEnergy;
import vanthoff.chemistry.thermochemistry.Thermochemistry;

/**
 * Solution: a cold pack is water plus ammonium nitrate. Dissolving NH4NO3 takes 25.7 kJ/mol.
 * The pack is modelled as 250 mL of water, density 1 kg/L.
 */
public class InstantColdPack {

    public static final Formula SALT = Formula.of("NH4NO3");
    public static final MolarEnergy DISSOLVING = MolarEnergy.ofKilojoulesPerMole(25.7);

    public static void main(String[] args) {
        System.out.println(saltNeeded(new Volume(0.250, Volume.Unit.L), 15));
    }

    public static Mass saltNeeded(Volume pack, double coolingCelsius) {
        Mass water = new Mass(pack.getInUnit(Volume.Unit.L), Mass.Unit.kg);
        Energy heat = Thermochemistry.heatOfWater(water, new TemperatureDifference(coolingCelsius, Temperature.Unit.degC));
        return Thermochemistry.massForHeat(heat, SALT, DISSOLVING);
    }
}
