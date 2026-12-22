package jquanta.chemistry.electrochemistry;

import jquanta.chemistry.elements.Element;
import org.djunits.quantity.AmountOfSubstance;
import org.djunits.quantity.Duration;
import org.djunits.quantity.ElectricCharge;
import org.djunits.quantity.ElectricCurrent;
import org.djunits.quantity.ElectricPotential;
import org.djunits.quantity.Energy;

import java.util.EnumMap;
import java.util.Map;

import static jquanta.chemistry.ChemicalConstants.FARADAY;

/// Batteries, lemon cells and electrolysis. A galvanic cell uses a spontaneous reaction to make a voltage. Electrolysis uses
/// a voltage to force a reaction, such as splitting water.
///
/// Standard reduction potentials are at 25 degrees Celsius and 1 mol/L. A more negative metal gives electrons more easily,
/// so it is the minus pole of the battery.
public final class Electrochemistry {

    private static final Map<Element, ElectricPotential> STANDARD_POTENTIAL = new EnumMap<>(Element.class);

    static {
        // Standard reduction potentials in volts, CRC / school tables. The ion is the common one used in school cells.
        put(Element.Li, -3.04);
        put(Element.K, -2.92);
        put(Element.Ca, -2.87);
        put(Element.Na, -2.71);
        put(Element.Mg, -2.37);
        put(Element.Al, -1.66);
        put(Element.Zn, -0.76);
        put(Element.Fe, -0.44);
        put(Element.Ni, -0.25);
        put(Element.Sn, -0.14);
        put(Element.Pb, -0.13);
        put(Element.Cu, 0.34);
        put(Element.Ag, 0.80);
        put(Element.Pt, 1.18);
        put(Element.Au, 1.50);
    }

    private Electrochemistry() {
    }

    /// True if this library knows the standard potential of this metal.
    public static boolean hasPotential(Element metal) {
        return STANDARD_POTENTIAL.containsKey(metal);
    }

    /// The standard reduction potential of this metal and its common ion.
    public static ElectricPotential standardPotential(Element metal) {
        ElectricPotential potential = STANDARD_POTENTIAL.get(metal);
        if (potential == null) {
            throw new IllegalArgumentException("We don't have a standard electrode potential of " + metal.elementName());
        }
        return potential;
    }

    /// The voltage of a cell made of two metals: E = E(plus pole) − E(minus pole). The metal with the lower potential is
    /// the minus pole, because it dissolves.
    public static ElectricPotential cellVoltage(Element first, Element second) {
        ElectricPotential a = standardPotential(first);
        ElectricPotential b = standardPotential(second);
        return a.si() >= b.si() ? a.subtract(b) : b.subtract(a);
    }

    /// The metal that is the minus pole: the one that gives electrons more easily.
    public static Element anode(Element first, Element second) {
        return standardPotential(first).si() <= standardPotential(second).si() ? first : second;
    }

    /// The metal that is the plus pole.
    public static Element cathode(Element first, Element second) {
        return anode(first, second) == first ? second : first;
    }

    /// The charge that this current carries in this time: Q = I · t.
    public static ElectricCharge charge(ElectricCurrent current, Duration time) {
        return current.multiply(time);
    }

    /// How many moles of electrons this charge is: n = Q / F. Faraday's law.
    public static AmountOfSubstance molesOfElectrons(ElectricCharge charge) {
        return AmountOfSubstance.ofSi(charge.si() / FARADAY.si());
    }

    /// How many moles of a substance electrolysis makes or uses. Each formula unit needs this many electrons: 2 for water
    /// making hydrogen, 4 for water making oxygen, 2 for copper plating.
    public static AmountOfSubstance molesFromCharge(ElectricCharge charge, int electronsPerFormula) {
        if (electronsPerFormula <= 0) {
            throw new IllegalArgumentException("A redox change needs at least one electron");
        }
        return molesOfElectrons(charge).scaleBy(1.0 / electronsPerFormula);
    }

    /// How many moles of a substance electrolysis makes or uses with this current in this time:
    /// n = I · t / (z · F), where z is the number of electrons per formula unit.
    public static AmountOfSubstance molesFromCurrent(ElectricCurrent current, Duration time, int electronsPerFormula) {
        return molesFromCharge(charge(current, time), electronsPerFormula);
    }

    /// The electrical energy of this charge at this voltage: E = Q · U.
    public static Energy electricalEnergy(ElectricCharge charge, ElectricPotential voltage) {
        return charge.multiply(voltage).as(Energy.Unit.J);
    }

    /// The energy to move this many moles of electrons across this voltage.
    public static Energy energyForElectrons(AmountOfSubstance molesOfElectrons, ElectricPotential voltage) {
        ElectricCharge charge = ElectricCharge.ofSi(molesOfElectrons.si() * FARADAY.si());
        return electricalEnergy(charge, voltage);
    }

    private static void put(Element element, double volts) {
        STANDARD_POTENTIAL.put(element, new ElectricPotential(volts, ElectricPotential.Unit.V));
    }
}
