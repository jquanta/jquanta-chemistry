package vanthoff.exercises.solutions.level2;

import vanthoff.chemistry.elements.Element;
import vanthoff.chemistry.formula.Compound;

/** Solution: compare the measured mass percentages with the four known compounds. */
public class MysteryWhitePowder {

    private static final Compound[] CANDIDATES = {
            Compound.TABLE_SALT, Compound.SUGAR, Compound.BAKING_SODA, Compound.CHALK
    };

    public static void main(String[] args) {
        System.out.println(identify(0, 0, 0, 39.3, 0, 60.7));
        System.out.println(identify(42.1, 6.5, 51.4, 0, 0, 0));
        System.out.println(identify(14.3, 1.2, 57.1, 27.4, 0, 0));
        System.out.println(identify(12.0, 0, 48.0, 0, 40.0, 0));
    }

    public static Compound identify(double carbon, double hydrogen, double oxygen, double sodium, double calcium,
                                    double chlorine) {
        Compound best = CANDIDATES[0];
        double bestError = Double.POSITIVE_INFINITY;
        for (Compound candidate : CANDIDATES) {
            double error = error(candidate, carbon, hydrogen, oxygen, sodium, calcium, chlorine);
            if (error < bestError) {
                bestError = error;
                best = candidate;
            }
        }
        return best;
    }

    private static double error(Compound compound, double carbon, double hydrogen, double oxygen, double sodium,
                                double calcium, double chlorine) {
        return square(percent(compound, Element.C) - carbon)
                + square(percent(compound, Element.H) - hydrogen)
                + square(percent(compound, Element.O) - oxygen)
                + square(percent(compound, Element.Na) - sodium)
                + square(percent(compound, Element.Ca) - calcium)
                + square(percent(compound, Element.Cl) - chlorine);
    }

    private static double percent(Compound compound, Element element) {
        return 100 * compound.formula().massFraction(element);
    }

    private static double square(double value) {
        return value * value;
    }
}
