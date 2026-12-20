package vanthoff.chemistry.internal;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class FractionTest {

    @Test
    public void testExactArithmetic() {
        Fraction half = Fraction.of(1, 2);
        Fraction third = Fraction.of(1, 3);
        assertEquals(Fraction.of(5, 6), half.add(third));
        assertEquals(Fraction.of(1, 6), half.multiply(third));
        assertEquals(2, Fraction.of(4, 2).longValueExact());
        assertTrue(Fraction.of(-2, 4).compareTo(Fraction.ZERO) < 0);
    }

    @Test
    public void testBalanceWater() {
        // H2 + O2 -> H2O : H: 2, 0, -2; O: 0, 2, -1
        int[] coefficients = EquationBalancer.balance(new int[][] {
                {2, 0, -2},
                {0, 2, -1}
        });
        assertEquals(2, coefficients[0]);
        assertEquals(1, coefficients[1]);
        assertEquals(2, coefficients[2]);
    }
}
