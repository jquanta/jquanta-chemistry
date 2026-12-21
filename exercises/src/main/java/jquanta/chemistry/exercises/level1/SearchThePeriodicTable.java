package jquanta.chemistry.exercises.level1;

import jquanta.chemistry.elements.Element;
import org.djunits.quantity.Density;
import org.djunits.quantity.Temperature;

import java.util.ArrayList;
import java.util.List;

/**
 * Solution of the exercise in exercises/docs/level-1/2_search_the_periodic_table.
 */
public class SearchThePeriodicTable {

    public static final Temperature ROOM = new Temperature(25, Temperature.Unit.degC);
    private static final Density WATER = new Density(1, Density.Unit.g_cm3);

    public static void main(String[] args) {
        System.out.println("Liquid at room temperature: " + liquidsAtRoomTemperature());
        System.out.println("Densest metal: " + densestMetal());
        System.out.println("Metals that float on water: " + metalsThatFloatOnWater());
    }

    public static List<Element> liquidsAtRoomTemperature() {
        List<Element> liquids = new ArrayList<>();
        for (Element element : Element.values()) {
            if (element.isLiquidAt(ROOM)) {
                liquids.add(element);
            }
        }
        return liquids;
    }

    public static Element densestMetal() {
        Element densest = null;
        for (Element element : Element.values()) {
            if (!element.isMetal() || !element.hasDensity()) {
                continue;
            }
            if (densest == null || element.density().si > densest.density().si) {
                densest = element;
            }
        }
        return densest;
    }

    public static List<Element> metalsThatFloatOnWater() {
        List<Element> floating = new ArrayList<>();
        for (Element element : Element.values()) {
            if (element.isMetal() && element.hasDensity() && element.density().si < WATER.si) {
                floating.add(element);
            }
        }
        return floating;
    }
}
