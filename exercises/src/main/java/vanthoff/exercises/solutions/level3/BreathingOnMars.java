package vanthoff.exercises.solutions.level3;

import org.djunits.quantity.AmountOfSubstance;
import org.djunits.quantity.ElectricPotential;
import org.djunits.quantity.Energy;
import org.djunits.quantity.Mass;
import vanthoff.chemistry.electrochemistry.Electrochemistry;
import vanthoff.chemistry.formula.Compound;
import vanthoff.chemistry.quantities.MolarEnergy;
import vanthoff.chemistry.thermochemistry.Thermochemistry;

/**
 * Solution: four astronauts each need 0.84 kg of oxygen a day. Electrolysis: 2 H2O -> 2 H2 + O2.
 * Splitting water takes 1.23 V, and 4 electrons per O2.
 */
public class BreathingOnMars {

    public static final int ASTRONAUTS = 4;
    public static final Mass OXYGEN_PER_PERSON = new Mass(0.84, Mass.Unit.kg);
    public static final ElectricPotential WATER_VOLTAGE = new ElectricPotential(1.23, ElectricPotential.Unit.V);

    public static void main(String[] args) {
        System.out.println("Water: " + waterNeeded());
        System.out.println("Energy: " + energyNeeded());
    }

    public static AmountOfSubstance oxygenNeeded() {
        Mass total = OXYGEN_PER_PERSON.scaleBy(ASTRONAUTS);
        return Compound.OXYGEN.molarMass().amountIn(total);
    }

    public static Mass waterNeeded() {
        // 2 H2O make 1 O2
        return Compound.WATER.molarMass().multiply(oxygenNeeded().scaleBy(2));
    }

    public static Energy energyNeeded() {
        AmountOfSubstance electrons = oxygenNeeded().scaleBy(4);
        return Electrochemistry.energyForElectrons(electrons, WATER_VOLTAGE);
    }

    public static MolarEnergy energyPerMoleOfWater() {
        return MolarEnergy.of(energyNeeded().scaleBy(1.0 / oxygenNeeded().scaleBy(2).si));
    }
}
