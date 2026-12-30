package jquanta.chemistry.exercises.level2;

import jquanta.chemistry.elements.Element;
import jquanta.chemistry.formula.Compound;
import jquanta.common.charts.SimpleChart;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/**
 * Solution of the exercise in exercises/docs/level-2/3_mystery_white_powder.
 */
public class MysteryWhitePowder {

    /** White powders that you can find in a kitchen or a school. */
    static final List<Compound> POWDERS = List.of(
            Compound.TABLE_SALT,
            Compound.SUGAR,
            Compound.of("grape sugar", "C6H12O6"),
            Compound.of("milk sugar", "C12H22O11"),
            Compound.BAKING_SODA,
            Compound.of("washing soda", "Na2CO3"),
            Compound.CHALK,
            Compound.of("citric acid", "C6H8O7"));

    static final List<Element> ELEMENTS =
            List.of(Element.H, Element.C, Element.O, Element.Na, Element.Cl, Element.Ca);

    /** What the lab found in each jar, in percent of the mass. An element that is not in the list, was not there. */
    static final Map<String, Map<Element, Double>> JARS = Map.of(
            "A", Map.of(Element.Na, 39.1, Element.Cl, 60.9),
            "B", Map.of(Element.Na, 27.6, Element.H, 1.1, Element.C, 14.1, Element.O, 57.2),
            "C", Map.of(Element.C, 39.8, Element.H, 6.8, Element.O, 53.4),
            "D", Map.of(Element.C, 42.3, Element.H, 6.4, Element.O, 51.3),
            "E", Map.of(Element.Na, 13.6, Element.H, 2.8, Element.C, 25.8, Element.O, 57.8));

    public static void main(String[] args) {
        for (Compound powder : POWDERS) {
            System.out.print(powder);
            for (Element element : ELEMENTS) {
                System.out.printf("  %s %.1f", element, percent(powder, element));
            }
            System.out.println();
        }
        for (String jar : List.of("A", "B", "C", "D", "E")) {
            List<Compound> best = closest(JARS.get(jar));
            System.out.printf("Jar %s: %s, distance %.1f%n", jar, best, distance(best.getFirst(), JARS.get(jar)));
        }
        for (double error : new double[] {0.1, 0.4, 1, 2, 3, 5}) {
            System.out.printf("Error %.1f:", error);
            for (Compound powder : POWDERS) {
                System.out.printf("  %s %.0f%%", powder.name(), 100 * howOftenRight(powder, error));
            }
            System.out.println();
        }
        chart().show();
    }

    /** Step 1: how many percent of the mass of this powder is this element. */
    static double percent(Compound powder, Element element) {
        return 100 * powder.formula().massFraction(element);
    }

    /** Step 2: how far this powder is from what the lab measured. Zero is a perfect match. */
    static double distance(Compound powder, Map<Element, Double> measured) {
        double sum = 0;
        for (Element element : ELEMENTS) {
            double difference = percent(powder, element) - measured.getOrDefault(element, 0.0);
            sum += difference * difference;
        }
        return Math.sqrt(sum);
    }

    /** Steps 2 and 3: the powders that are closest. More than one, if the program cannot see a difference. */
    static List<Compound> closest(Map<Element, Double> measured) {
        double smallest = Double.POSITIVE_INFINITY;
        for (Compound powder : POWDERS) {
            smallest = Math.min(smallest, distance(powder, measured));
        }
        List<Compound> best = new ArrayList<>();
        for (Compound powder : POWDERS) {
            if (distance(powder, measured) < smallest + 1e-9) {
                best.add(powder);
            }
        }
        return best;
    }

    /** Step 5: a lab that makes errors. Most of its numbers are less than this many points wrong. */
    static Map<Element, Double> measure(Compound powder, double error, Random random) {
        Map<Element, Double> measured = new HashMap<>();
        for (Element element : ELEMENTS) {
            measured.put(element, percent(powder, element) + error * random.nextGaussian());
        }
        return measured;
    }

    /** Step 5: in which part of 2,000 measurements the right powder is in the answer. */
    static double howOftenRight(Compound powder, double error) {
        Random random = new Random(1);
        int right = 0;
        for (int i = 0; i < 2000; i++) {
            if (closest(measure(powder, error, random)).contains(powder)) {
                right++;
            }
        }
        return right / 2000.0;
    }

    /** Step 5: how often the program is right, for a better or a worse lab. */
    static SimpleChart chart() {
        SimpleChart chart = new SimpleChart("How often is the answer right?");
        chart.setXAxis("Error of the lab (percentage points)");
        chart.setYAxis("Right answers (%)");
        for (Compound powder : List.of(Compound.TABLE_SALT, Compound.BAKING_SODA, Compound.SUGAR)) {
            for (double error = 0; error <= 10; error += 0.5) {
                chart.addPoint(powder.name(), error, 100 * howOftenRight(powder, error));
            }
        }
        return chart;
    }
}
