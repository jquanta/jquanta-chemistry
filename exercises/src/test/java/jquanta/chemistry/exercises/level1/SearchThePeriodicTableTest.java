package jquanta.chemistry.exercises.level1;

import jquanta.chemistry.elements.Element;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

/**
 * Checks your methods in SearchThePeriodicTable. The tests are switched off: remove the line with @Disabled to switch one on.
 */

public class SearchThePeriodicTableTest {

    @Disabled("Step 1: remove this line")
    @Test
    public void testLiquids() {
        Assertions.assertTrue(SearchThePeriodicTable.liquidsAtRoomTemperature().contains(Element.Hg));
        Assertions.assertTrue(SearchThePeriodicTable.liquidsAtRoomTemperature().contains(Element.Br));
    }

    @Disabled("Step 2: remove this line")
    @Test
    public void testDensestMetal() {
        Assertions.assertEquals(Element.Os, SearchThePeriodicTable.densestMetal());
    }

    @Disabled("Step 3: remove this line")
    @Test
    public void testMetalsThatFloat() {
        Assertions.assertTrue(SearchThePeriodicTable.metalsThatFloatOnWater().contains(Element.Li));
        Assertions.assertTrue(SearchThePeriodicTable.metalsThatFloatOnWater().contains(Element.K));
        Assertions.assertFalse(SearchThePeriodicTable.metalsThatFloatOnWater().contains(Element.Fe));
    }
}
