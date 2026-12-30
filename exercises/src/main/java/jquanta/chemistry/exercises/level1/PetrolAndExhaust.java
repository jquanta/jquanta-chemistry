package jquanta.chemistry.exercises.level1;

import jquanta.chemistry.formula.Formula;
import jquanta.chemistry.gases.GasLaws;
import jquanta.chemistry.reaction.Reaction;
import jquanta.chemistry.stoichiometry.Stoichiometry;
import org.djunits.quantity.Length;
import org.djunits.quantity.Mass;
import org.djunits.quantity.Pressure;
import org.djunits.quantity.Temperature;
import org.djunits.quantity.Volume;

/**
 * Solution of the exercise in exercises/docs/level-1/3_petrol_and_exhaust.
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
        System.out.println("In:  " + TANK.add(oxygenFor(TANK)));
        System.out.println("Out: " + made(CARBON_DIOXIDE, TANK).add(made(WATER, TANK)));
        Volume cloud = cloud(made(CARBON_DIOXIDE, TANK));
        System.out.println("The cloud of carbon dioxide: " + cloud.getInUnit(Volume.Unit.m3) + " m3");
        double kilometers = DISTANCE.getInUnit(Length.Unit.km);
        System.out.println("For every km: " + cloud.getInUnit(Volume.Unit.L) / kilometers + " L, "
                + made(CARBON_DIOXIDE, TANK).getInUnit(Mass.Unit.g) / kilometers + " g");
    }

    /** Step 1: petrol burns. The balanced reaction. */
    static Reaction burning() {
        return Reaction.unbalanced("C8H18 + O2", "CO2 + H2O").balance();
    }

    /** Step 2: how much of this product comes out, if this much petrol burns. */
    static Mass made(Formula product, Mass petrol) {
        return Stoichiometry.massOfProduct(burning(), PETROL, petrol, product);
    }

    /** Step 3: how much oxygen the petrol takes from the air. */
    static Mass oxygenFor(Mass petrol) {
        double perMolecule = 25.0 / 2;
        return OXYGEN.molarMass().multiply(PETROL.molarMass().amountIn(petrol).scaleBy(perMolecule));
    }

    /** Step 4: how much room this much carbon dioxide takes. */
    static Volume cloud(Mass carbonDioxide) {
        return GasLaws.volume(CARBON_DIOXIDE.molarMass().amountIn(carbonDioxide), AIR, OUTSIDE);
    }
}
