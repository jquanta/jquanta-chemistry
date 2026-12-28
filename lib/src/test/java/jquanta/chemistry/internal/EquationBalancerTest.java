package jquanta.chemistry.internal;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class EquationBalancerTest {

    @Test
    public void testBalanceRust() {
        // Fe + O2 -> Fe2O3 : Fe: 1, 0, -2; O: 0, 2, -3. The answer is 4 Fe + 3 O2 -> 2 Fe2O3.
        assertArrayEquals(new int[] {4, 3, 2}, EquationBalancer.balance(new int[][] {
                {1, 0, -2},
                {0, 2, -3}
        }));
    }

    @Test
    public void testAFamousHardOne() {
        // 10 Cr7N66H96C42O24 + 1176 KMnO4 + 1399 H2SO4 -> 35 K2Cr2O7 + 1176 MnSO4 + 420 CO2 + 660 KNO3 + 223 K2SO4 + 1879 H2O
        assertArrayEquals(new int[] {10, 1176, 1399, 35, 1176, 420, 660, 223, 1879}, EquationBalancer.balance(new int[][] {
                {7, 0, 0, -2, 0, 0, 0, 0, 0}, // Cr
                {66, 0, 0, 0, 0, 0, -1, 0, 0}, // N
                {96, 0, 2, 0, 0, 0, 0, 0, -2}, // H
                {42, 0, 0, 0, 0, -1, 0, 0, 0}, // C
                {24, 4, 4, -7, -4, -2, -3, -4, -1}, // O
                {0, 1, 0, -2, 0, 0, -1, -2, 0}, // K
                {0, 1, 0, 0, -1, 0, 0, 0, 0}, // Mn
                {0, 0, 1, 0, -1, 0, 0, -1, 0} // S
        }));
    }

    @Test
    public void testNoAnswer() {
        // H2 -> O2 : H: 2, 0; O: 0, -2. Only zero of each would work.
        assertEquals(0, EquationBalancer.balance(new int[][] {
                {2, 0},
                {0, -2}
        }).length);
    }

    @Test
    public void testNumbersTooBigForJava() {
        // The answer would need coefficients of about 10 billion, which do not fit in an int
        int[] coefficients = EquationBalancer.balance(new int[][] {
                {99991, -99989, 0},
                {0, 99971, -99961}
        });
        assertEquals(0, coefficients.length);
    }

    @Test
    public void testBadMatrix() {
        assertThrows(IllegalArgumentException.class, () -> EquationBalancer.balance(new int[0][0]));
        assertThrows(IllegalArgumentException.class, () -> EquationBalancer.balance(new int[][] {{}}));
        assertThrows(IllegalArgumentException.class, () -> EquationBalancer.balance(new int[][] {
                {1, 0, -2},
                {0, 2}
        }));
    }
}
