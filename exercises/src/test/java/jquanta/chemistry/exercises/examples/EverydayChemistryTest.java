package jquanta.chemistry.exercises.examples;

import jquanta.chemistry.formula.Compound;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** The example itself opens a chart, so this test only checks a number that the example prints. */
public class EverydayChemistryTest {

    @Test
    public void testWaterMass() {
        assertEquals(18.015, Compound.WATER.molarMass().gramsPerMole(), 1e-9);
    }
}
