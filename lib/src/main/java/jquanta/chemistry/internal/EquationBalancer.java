package jquanta.chemistry.internal;

import jquanta.common.Fraction;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

/// Balances a chemical equation with exact fractions. Each row of the matrix is an element or the charge, and each column is
/// a substance. Reactants count as positive, products as negative. The coefficients are the null space of that matrix.
///
/// This class is public because the reaction package needs it, but it is not meant for your own program.
public final class EquationBalancer {

    private static final Fraction MINUS_ONE = new Fraction(-1, 1);

    private EquationBalancer() {
    }

    /// Finds the coefficients of an equation.
    ///
    /// @param matrix rows are conserved quantities, columns are substances
    /// @return the smallest positive whole-number coefficients, or an empty array if the equation cannot be balanced
    /// @throws ArithmeticException if a number on the way is too large for a [Fraction]. No real reaction comes close
    public static int[] balance(int[][] matrix) {
        if (matrix.length == 0 || matrix[0].length == 0) {
            throw new IllegalArgumentException("A reaction needs substances on both sides");
        }
        int rows = matrix.length;
        int cols = matrix[0].length;
        Fraction[][] a = new Fraction[rows][cols];
        for (int r = 0; r < rows; r++) {
            if (matrix[r].length != cols) {
                throw new IllegalArgumentException("Every row of the equation matrix must have the same length");
            }
            for (int c = 0; c < cols; c++) {
                a[r][c] = new Fraction(matrix[r][c], 1);
            }
        }

        int[] pivotColumn = new int[rows];
        int rank = 0;
        for (int col = 0; col < cols && rank < rows; col++) {
            // Fractions are exact, so every row without a 0 here is equally good
            int pivot = rank;
            while (pivot < rows && isZero(a[pivot][col])) {
                pivot++;
            }
            if (pivot == rows) {
                continue;
            }
            Fraction[] swap = a[rank];
            a[rank] = a[pivot];
            a[pivot] = swap;

            Fraction oneOverPivot = new Fraction(a[rank][col].denominator(), a[rank][col].numerator());
            for (int c = 0; c < cols; c++) {
                a[rank][c] = a[rank][c].times(oneOverPivot);
            }
            for (int r = 0; r < rows; r++) {
                if (r == rank || isZero(a[r][col])) {
                    continue;
                }
                Fraction minusFactor = a[r][col].times(MINUS_ONE);
                for (int c = 0; c < cols; c++) {
                    a[r][c] = a[r][c].plus(minusFactor.times(a[rank][c]));
                }
            }
            pivotColumn[rank] = col;
            rank++;
        }

        boolean[] isPivot = new boolean[cols];
        for (int i = 0; i < rank; i++) {
            isPivot[pivotColumn[i]] = true;
        }
        List<Integer> free = new ArrayList<>();
        for (int c = 0; c < cols; c++) {
            if (!isPivot[c]) {
                free.add(c);
            }
        }
        if (free.isEmpty()) {
            return new int[0];
        }

        // One free variable is the school case. If there are more, we still try each free column as 1 and keep a
        // solution that uses every substance.
        for (int freeIndex : free) {
            Fraction[] solution = new Fraction[cols];
            for (int c = 0; c < cols; c++) {
                solution[c] = Fraction.ZERO;
            }
            solution[freeIndex] = Fraction.ONE;
            for (int i = rank - 1; i >= 0; i--) {
                int col = pivotColumn[i];
                Fraction sum = Fraction.ZERO;
                for (int c = col + 1; c < cols; c++) {
                    sum = sum.plus(a[i][c].times(solution[c]));
                }
                solution[col] = sum.times(MINUS_ONE);
            }
            int[] integers = toSmallestIntegers(solution);
            if (integers != null && allNonZero(integers) && conserves(matrix, integers)) {
                if (allPositive(integers) || allNegative(integers)) {
                    return allPositive(integers) ? integers : negate(integers);
                }
            }
        }
        return new int[0];
    }

    private static boolean isZero(Fraction fraction) {
        return fraction.numerator() == 0;
    }

    private static boolean conserves(int[][] matrix, int[] coefficients) {
        for (int[] row : matrix) {
            long sum = 0;
            for (int c = 0; c < coefficients.length; c++) {
                sum += (long) row[c] * coefficients[c];
            }
            if (sum != 0) {
                return false;
            }
        }
        return true;
    }

    private static int[] toSmallestIntegers(Fraction[] values) {
        BigInteger lcm = BigInteger.ONE;
        for (Fraction value : values) {
            lcm = lcm(lcm, BigInteger.valueOf(value.denominator()));
        }
        BigInteger[] whole = new BigInteger[values.length];
        BigInteger gcd = BigInteger.ZERO;
        for (int i = 0; i < values.length; i++) {
            whole[i] = BigInteger.valueOf(values[i].numerator())
                    .multiply(lcm.divide(BigInteger.valueOf(values[i].denominator())));
            gcd = gcd.gcd(whole[i].abs());
        }
        if (gcd.signum() == 0) {
            return null;
        }
        int[] result = new int[values.length];
        for (int i = 0; i < values.length; i++) {
            try {
                result[i] = whole[i].divide(gcd).intValueExact();
            } catch (ArithmeticException e) {
                return null;
            }
        }
        return result;
    }

    private static BigInteger lcm(BigInteger a, BigInteger b) {
        return a.divide(a.gcd(b)).multiply(b);
    }

    private static boolean allNonZero(int[] values) {
        for (int value : values) {
            if (value == 0) {
                return false;
            }
        }
        return true;
    }

    private static boolean allPositive(int[] values) {
        for (int value : values) {
            if (value <= 0) {
                return false;
            }
        }
        return true;
    }

    private static boolean allNegative(int[] values) {
        for (int value : values) {
            if (value >= 0) {
                return false;
            }
        }
        return true;
    }

    private static int[] negate(int[] values) {
        int[] result = new int[values.length];
        for (int i = 0; i < values.length; i++) {
            result[i] = -values[i];
        }
        return result;
    }
}
