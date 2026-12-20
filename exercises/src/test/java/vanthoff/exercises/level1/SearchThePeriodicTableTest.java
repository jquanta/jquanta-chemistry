package vanthoff.exercises.level1;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import vanthoff.chemistry.elements.Element;

/**
 * Checks your methods in SearchThePeriodicTable. On this branch, the tests are all switched on.
 */

public class SearchThePeriodicTableTest {

    @Test
    public void testLiquids() {
        Assertions.assertTrue(SearchThePeriodicTable.liquidsAtRoomTemperature().contains(Element.Hg));
        Assertions.assertTrue(SearchThePeriodicTable.liquidsAtRoomTemperature().contains(Element.Br));
    }

    @Test
    public void testDensestMetal() {
        Assertions.assertEquals(Element.Os, SearchThePeriodicTable.densestMetal());
    }

    @Test
    public void testMetalsThatFloat() {
        Assertions.assertTrue(SearchThePeriodicTable.metalsThatFloatOnWater().contains(Element.Li));
        Assertions.assertTrue(SearchThePeriodicTable.metalsThatFloatOnWater().contains(Element.K));
        Assertions.assertFalse(SearchThePeriodicTable.metalsThatFloatOnWater().contains(Element.Fe));
    }
}
