package jquanta.chemistry.internal;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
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
    public void testSubtractDivideAndSign() {
        Fraction half = Fraction.of(1, 2);
        Fraction third = Fraction.of(1, 3);
        assertEquals(Fraction.of(1, 6), half.subtract(third));
        assertEquals(Fraction.of(3, 2), half.divide(third));
        assertEquals(Fraction.of(1, 2), Fraction.of(-1, -2));
        assertEquals(Fraction.of(1, 2), Fraction.of(-1, 2).abs());
        assertEquals(-1, Fraction.of(1, -2).signum());
        assertEquals(0, Fraction.ZERO.signum());
        assertEquals(0.75, Fraction.of(3, 4).doubleValue(), 0);
        assertTrue(Fraction.of(0, 5).isZero());
    }

    @Test
    public void testEqualFractions() {
        assertEquals(Fraction.of(2, 4), Fraction.of(1, 2));
        assertEquals(Fraction.of(2, 4).hashCode(), Fraction.of(1, 2).hashCode());
        assertNotEquals(Fraction.of(1, 2), Fraction.of(1, 3));
        assertNotEquals(Fraction.of(1, 3), Fraction.of(2, 3));
        assertNotEquals(Fraction.of(1, 2), (Object) 0.5);
    }

    @Test
    public void testFractionAsText() {
        assertEquals("3/4", Fraction.of(6, 8).toString());
        assertEquals("-2", Fraction.of(4, -2).toString());
    }

    @Test
    public void testImpossibleFractions() {
        assertThrows(ArithmeticException.class, () -> Fraction.of(1, 0));
        assertThrows(ArithmeticException.class, () -> Fraction.ONE.divide(Fraction.ZERO));
        assertThrows(ArithmeticException.class, () -> Fraction.of(1, 2).longValueExact());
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
