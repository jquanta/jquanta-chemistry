package jquanta.chemistry.exercises.level1;

import jquanta.chemistry.formula.Formula;
import jquanta.chemistry.reaction.Reaction;
import org.djunits.quantity.Length;
import org.djunits.quantity.Mass;
import org.djunits.quantity.Pressure;
import org.djunits.quantity.Temperature;
import org.djunits.quantity.Volume;

/**
 * Exercise: a car burns 37 kg of petrol. How heavy is what comes out of the exhaust?
 *
 * The assignment is in exercises/docs/level-1/3_petrol_and_exhaust. Every method below that says TODO is yours to finish.
 */
public class PetrolAndExhaust {

    /** Petrol is a mix of many liquids. We take one of them: octane. */
    static final Formula PETROL = Formula.of("C8H18");
    static final Formula OXYGEN = Formula.of("O2");
    static final Formula CARBON_DIOXIDE = Formula.of("CO2");
    static final Formula WATER = Formula.of("H2O");

    /** A full tank of 50 liters. */
    static final Mass TANK = new Mass(37, Mass.Unit.kg);
    /** How far this car drives on a full tank: it uses 6 liters for every 100 km. */
    static final Length DISTANCE = new Length(833, Length.Unit.km);

    static final Temperature OUTSIDE = new Temperature(20, Temperature.Unit.degC);
    static final Pressure AIR = new Pressure(1, Pressure.Unit.atm);

    public static void main(String[] args) {
        System.out.println("The reaction: " + burning());
        System.out.println("Carbon dioxide: " + made(CARBON_DIOXIDE, TANK));
        System.out.println("Water: " + made(WATER, TANK));
        System.out.println("Oxygen: " + oxygenFor(TANK));
    }

    /** Step 1: petrol burns. The balanced reaction. */
    static Reaction burning() {
        return null; // TODO
    }

    /** Step 2: how much of this product comes out, if this much petrol burns. */
    static Mass made(Formula product, Mass petrol) {
        return null; // TODO
    }

    /** Step 3: how much oxygen the petrol takes from the air. */
    static Mass oxygenFor(Mass petrol) {
        return null; // TODO
    }

    /** Step 4: how much room this much carbon dioxide takes. */
    static Volume cloud(Mass carbonDioxide) {
        return null; // TODO
    }
}
