package jquanta.chemistry.exercises.level2;

import jquanta.chemistry.formula.Formula;
import jquanta.chemistry.quantities.MolarEnergy;
import jquanta.chemistry.thermochemistry.Thermochemistry;
import org.djunits.quantity.Energy;
import org.djunits.quantity.Mass;
import org.djunits.quantity.Temperature;
import org.djunits.quantity.TemperatureDifference;
import org.djunits.quantity.Volume;

/**
 * Solution of the exercise in exercises/docs/level-2/4_instant_cold_pack.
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
