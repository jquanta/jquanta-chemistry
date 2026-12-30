package jquanta.chemistry.exercises.level2;

import jquanta.chemistry.ChemicalConstants;
import jquanta.chemistry.electrochemistry.Electrochemistry;
import jquanta.chemistry.elements.Element;
import jquanta.common.charts.SimpleChart;
import org.djunits.quantity.AmountOfSubstance;
import org.djunits.quantity.Duration;
import org.djunits.quantity.ElectricCharge;
import org.djunits.quantity.ElectricCurrent;
import org.djunits.quantity.ElectricPotential;
import org.djunits.quantity.Energy;
import org.djunits.quantity.Mass;

import java.util.List;
import java.util.Map;

/**
 * Solution of the exercise in exercises/docs/level-2/1_the_better_lemon_battery.
 */
public class TheBetterLemonBattery {

    /** All metals that the library has a voltage for. */
    static final List<Element> METALS = List.of(Element.Li, Element.K, Element.Ca, Element.Na, Element.Mg, Element.Al,
            Element.Zn, Element.Fe, Element.Ni, Element.Sn, Element.Pb, Element.Cu, Element.Ag, Element.Au);

    /** How many electrons one atom gives away, for the metals that give them away easily. */
    static final Map<Element, Integer> ELECTRONS = Map.of(Element.Li, 1, Element.K, 1, Element.Ca, 2, Element.Na, 1,
            Element.Mg, 2, Element.Al, 3, Element.Zn, 2, Element.Fe, 2);

    static final Mass GRAM = new Mass(1, Mass.Unit.g);

    /** Two metals, and the voltage between them. */
    record Pair(Element first, Element second, ElectricPotential voltage) {
    }

    public static void main(String[] args) {
        System.out.println("Zinc and copper: " + Electrochemistry.cellVoltage(Element.Zn, Element.Cu));
        Pair best = bestPair(METALS);
        System.out.println("Best pair: " + best);
        System.out.println("Best pair in the kitchen: " + bestPair(List.of(Element.Mg, Element.Al, Element.Zn, Element.Fe,
                Element.Ni, Element.Sn, Element.Cu, Element.Ag)));
        for (Element metal : METALS) {
            if (ELECTRONS.containsKey(metal)) {
                System.out.printf("1 gram of %-9s %.2f Ah, with copper %.2f V, so %.2f Wh%n", metal.elementName(),
                        chargeIn(GRAM, metal).getInUnit(ElectricCharge.Unit.Ah),
                        Electrochemistry.cellVoltage(metal, Element.Cu).si,
                        energyIn(GRAM, metal).getInUnit(Energy.Unit.Wh));
            }
        }
        ElectricCurrent small = new ElectricCurrent(1, ElectricCurrent.Unit.mA);
        Duration time = chargeIn(GRAM, Element.Zn).divide(small);
        System.out.println("1 gram of zinc gives 1 mA for " + time.getInUnit(Duration.Unit.day) + " days");
        chart().show();
    }

    /** Step 2: the pair with the highest voltage. */
    static Pair bestPair(List<Element> metals) {
        Pair best = null;
        for (Element first : metals) {
            for (Element second : metals) {
                ElectricPotential voltage = Electrochemistry.cellVoltage(first, second);
                if (best == null || voltage.gt(best.voltage())) {
                    best = new Pair(first, second, voltage);
                }
            }
        }
        return best;
    }

    /** Step 3: the charge that all atoms in this piece of metal give away together. */
    static ElectricCharge chargeIn(Mass mass, Element metal) {
        AmountOfSubstance electrons = metal.molarMass().amountIn(mass).scaleBy(ELECTRONS.get(metal));
        return ElectricCharge.ofSi(electrons.si * ChemicalConstants.FARADAY.si);
    }

    /** Step 4: the energy that this piece of metal gives, in a battery with copper. */
    static Energy energyIn(Mass mass, Element metal) {
        return Electrochemistry.electricalEnergy(chargeIn(mass, metal), Electrochemistry.cellVoltage(metal, Element.Cu));
    }

    /** Step 4: the voltage of a battery with copper, against the charge in one gram. */
    static SimpleChart chart() {
        SimpleChart chart = new SimpleChart("Which metal is best for a battery?");
        chart.setXAxis("Charge in 1 gram (Ah)");
        chart.setYAxis("Voltage with copper (V)");
        for (Element metal : List.of(Element.Li, Element.Al, Element.Mg, Element.Ca, Element.Na, Element.Zn)) {
            chart.addPoint(metal.elementName(), chargeIn(GRAM, metal).getInUnit(ElectricCharge.Unit.Ah),
                    Electrochemistry.cellVoltage(metal, Element.Cu).si);
        }
        return chart;
    }
}
