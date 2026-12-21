package jquanta.chemistry.exercises.level1;

import jquanta.chemistry.formula.Compound;
import jquanta.chemistry.gases.GasLaws;
import jquanta.chemistry.quantities.Concentration;
import org.djunits.quantity.AmountOfSubstance;
import org.djunits.quantity.Mass;
import org.djunits.quantity.Pressure;
import org.djunits.quantity.Temperature;
import org.djunits.quantity.Volume;

/**
 * Solution of the exercise in exercises/docs/level-1/4_baking_soda_balloon.
 */
public class BakingSodaBalloon {

    public static final Temperature ROOM = new Temperature(20, Temperature.Unit.degC);
    public static final Pressure AIR = new Pressure(1, Pressure.Unit.atm);
    public static final Concentration VINEGAR = Concentration.ofMolesPerLiter(0.83);

    public static void main(String[] args) {
        Volume balloon = new Volume(1, Volume.Unit.L);
        System.out.println(bakingSodaFor(balloon));
        System.out.println(vinegarFor(balloon));
    }

    public static AmountOfSubstance carbonDioxideIn(Volume balloon) {
        return GasLaws.amount(AIR, balloon, ROOM);
    }

    public static Mass bakingSodaFor(Volume balloon) {
        return Compound.BAKING_SODA.molarMass().multiply(carbonDioxideIn(balloon));
    }

    public static Volume vinegarFor(Volume balloon) {
        return VINEGAR.volumeFor(carbonDioxideIn(balloon));
    }
}
