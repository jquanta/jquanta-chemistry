package jquanta.chemistry.exercises.level1;

import jquanta.chemistry.elements.Element;
import jquanta.common.charts.SimpleChart;
import org.djunits.quantity.Density;
import org.djunits.quantity.Temperature;

import java.util.List;

/**
 * Exercise: how many elements are liquid in your room?
 *
 * The assignment is in exercises/docs/level-1/2_search_the_periodic_table. Every method below that says TODO is yours to
 * finish.
 */
public class SearchThePeriodicTable {

    /** A normal room. */
    static final Temperature ROOM = celsius(25);
    /** A cubic centimeter of water weighs 1 gram. */
    static final Density WATER = new Density(1, Density.Unit.g_cm3);

    public static void main(String[] args) {
        System.out.println("Liquid in your room: " + liquidsAt(ROOM));
        System.out.println("Densest metal: " + densestMetal());
        System.out.println("Metals that float on water: " + metalsThatFloatOnWater());
    }

    /** Steps 1 and 4: all elements that are liquid at this temperature. */
    static List<Element> liquidsAt(Temperature temperature) {
        return List.of(); // TODO
    }

    /** Step 2: the metal with the highest density. */
    static Element densestMetal() {
        return null; // TODO
    }

    /** Step 3: all metals that are lighter than water. */
    static List<Element> metalsThatFloatOnWater() {
        return List.of(); // TODO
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
