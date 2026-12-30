package jquanta.chemistry.exercises.level1;

import jquanta.chemistry.elements.Element;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.List;

/**
 * Checks your methods in SearchThePeriodicTable. The tests are switched off: remove the line with @Disabled to switch one
 * on. They don't give away the answers.
 */
public class SearchThePeriodicTableTest {

    @Disabled("Step 1: remove this line")
    @Test
    public void testLiquids() {
        List<Element> hot = SearchThePeriodicTable.liquidsAt(SearchThePeriodicTable.celsius(700));
        Assertions.assertTrue(hot.contains(Element.Al), "Aluminum is liquid at 700 degrees");
        Assertions.assertFalse(hot.contains(Element.Fe), "Iron is still solid at 700 degrees");
        Assertions.assertFalse(hot.contains(Element.O), "Oxygen is a gas at 700 degrees");
    }

    @Disabled("Step 2: remove this line")
    @Test
    public void testDensestMetal() {
        Element densest = SearchThePeriodicTable.densestMetal();
        Assertions.assertNotNull(densest, "densestMetal still returns null");
        Assertions.assertTrue(densest.isMetal());
        Assertions.assertTrue(densest.density().gt(Element.Au.density()), "There is a metal that is even denser than gold");
    }

    @Disabled("Step 3: remove this line")
    @Test
    public void testMetalsThatFloat() {
        List<Element> floating = SearchThePeriodicTable.metalsThatFloatOnWater();
        Assertions.assertFalse(floating.isEmpty(), "Some metals do float");
        for (Element metal : floating) {
            Assertions.assertTrue(metal.isMetal(), metal + " is not a metal");
            Assertions.assertTrue(metal.density().lt(SearchThePeriodicTable.WATER), metal + " sinks");
        }
    }
}
