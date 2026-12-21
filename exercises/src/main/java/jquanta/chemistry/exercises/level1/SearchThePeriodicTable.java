package jquanta.chemistry.exercises.level1;

import jquanta.chemistry.elements.Element;
import org.djunits.quantity.Temperature;

import java.util.List;

/**
 * Exercise: which elements are liquid at room temperature, which metal is densest, and which metals float on water?
 *
 * The assignment is in exercises/docs/level-1/2_search_the_periodic_table.
 */
public class SearchThePeriodicTable {

    public static final Temperature ROOM = new Temperature(25, Temperature.Unit.degC);

    public static void main(String[] args) {
        System.out.println("Liquid at room temperature: " + liquidsAtRoomTemperature());
        System.out.println("Densest metal: " + densestMetal());
        System.out.println("Metals that float on water: " + metalsThatFloatOnWater());
    }

    public static List<Element> liquidsAtRoomTemperature() {
        return List.of(); // TODO
    }

    public static Element densestMetal() {
        return null; // TODO
    }

    public static List<Element> metalsThatFloatOnWater() {
        return List.of(); // TODO
    }
}
