package jquanta.chemistry.exercises.level1;

import jquanta.chemistry.elements.Element;
import jquanta.common.charts.SimpleChart;
import org.djunits.quantity.Density;
import org.djunits.quantity.Temperature;

import java.util.ArrayList;
import java.util.List;

/**
 * Solution of the exercise in exercises/docs/level-1/2_search_the_periodic_table.
 */
public class SearchThePeriodicTable {

    /** A normal room. */
    static final Temperature ROOM = celsius(25);
    /** A cubic centimeter of water weighs 1 gram. */
    static final Density WATER = new Density(1, Density.Unit.g_cm3);

    public static void main(String[] args) {
        for (int degrees : new int[] {25, 30, 40}) {
            System.out.println("Liquid at " + degrees + " degrees: " + liquidsAt(celsius(degrees)));
        }
        System.out.println("Densest metal: " + densestMetal() + ", " + densestMetal().density());
        System.out.println("Metals that float on water: " + metalsThatFloatOnWater());
        int most = 0;
        int best = 0;
        for (int degrees = -270; degrees <= 6000; degrees += 10) {
            int number = liquidsAt(celsius(degrees)).size();
            if (number > most) {
                most = number;
                best = degrees;
            }
        }
        System.out.println("Most liquids: " + most + ", at " + best + " degrees");
        System.out.println("Liquid at 5,500 degrees: " + liquidsAt(celsius(5500)));
        chart().show();
    }

    /** Steps 1 and 4: all elements that are liquid at this temperature. */
    static List<Element> liquidsAt(Temperature temperature) {
        List<Element> liquids = new ArrayList<>();
        for (Element element : Element.values()) {
            if (element.isLiquidAt(temperature)) {
                liquids.add(element);
            }
        }
        return liquids;
    }

    /** Step 2: the metal with the highest density. */
    static Element densestMetal() {
        Element densest = null;
        for (Element element : Element.values()) {
            if (element.isMetal() && element.hasDensity()) {
                if (densest == null || element.density().gt(densest.density())) {
                    densest = element;
                }
            }
        }
        return densest;
    }

    /** Step 3: all metals that are lighter than water. */
    static List<Element> metalsThatFloatOnWater() {
        List<Element> floating = new ArrayList<>();
        for (Element element : Element.values()) {
            if (element.isMetal() && element.hasDensity() && element.density().lt(WATER)) {
                floating.add(element);
            }
        }
        return floating;
    }

    /** Step 4: how many elements are liquid, from the coldest cold to 6,000 degrees. */
    static SimpleChart chart() {
        SimpleChart chart = new SimpleChart("How many elements are liquid?");
        chart.setXAxis("Temperature (°C)");
        chart.setYAxis("Number of liquid elements");
        for (int degrees = -270; degrees <= 6000; degrees += 10) {
            chart.addPoint("Liquid", degrees, liquidsAt(celsius(degrees)).size());
        }
        return chart;
    }

    static Temperature celsius(double degrees) {
        return new Temperature(degrees, Temperature.Unit.degC);
    }
}
