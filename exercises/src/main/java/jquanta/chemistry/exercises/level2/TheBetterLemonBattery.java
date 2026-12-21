package jquanta.chemistry.exercises.level2;

import jquanta.chemistry.electrochemistry.Electrochemistry;
import jquanta.chemistry.elements.Element;
import org.djunits.quantity.ElectricPotential;

/**
 * Solution of the exercise in exercises/docs/level-2/1_the_better_lemon_battery.
 */
public class TheBetterLemonBattery {

    private static final Element[] METALS = {
            Element.Li, Element.K, Element.Ca, Element.Na, Element.Mg, Element.Al, Element.Zn,
            Element.Fe, Element.Ni, Element.Sn, Element.Pb, Element.Cu, Element.Ag, Element.Au
    };

    public static void main(String[] args) {
        Element[] pair = bestPair();
        System.out.println(pair[0] + " and " + pair[1] + " give " + bestVoltage());
        System.out.println("Lithium and copper: " + Electrochemistry.cellVoltage(Element.Li, Element.Cu));
        System.out.println("Zinc and copper: " + Electrochemistry.cellVoltage(Element.Zn, Element.Cu));
    }

    public static ElectricPotential bestVoltage() {
        return Electrochemistry.cellVoltage(bestPair()[0], bestPair()[1]);
    }

    public static Element[] bestPair() {
        Element first = METALS[0];
        Element second = METALS[1];
        double best = -1;
        for (int i = 0; i < METALS.length; i++) {
            for (int j = i + 1; j < METALS.length; j++) {
                double voltage = Electrochemistry.cellVoltage(METALS[i], METALS[j]).si;
                if (voltage > best) {
                    best = voltage;
                    first = METALS[i];
                    second = METALS[j];
                }
            }
        }
        return new Element[] {first, second};
    }
}
