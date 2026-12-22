package jquanta.chemistry.internal;

import java.math.BigInteger;
import java.util.Objects;

/// An exact fraction of two integers. Balancing a chemical equation is linear algebra, and floating-point numbers would
/// sometimes give 1.999999 instead of 2.
///
/// This class is public because the reaction package needs it, but it is not meant for your own program.
public final class Fraction implements Comparable<Fraction> {

    /// The fraction 0.
    public static final Fraction ZERO = new Fraction(BigInteger.ZERO, BigInteger.ONE);
    /// The fraction 1.
    public static final Fraction ONE = new Fraction(BigInteger.ONE, BigInteger.ONE);

    private final BigInteger numerator;
    private final BigInteger denominator;

    private Fraction(BigInteger numerator, BigInteger denominator) {
        if (denominator.signum() == 0) {
            throw new ArithmeticException("A fraction cannot have denominator 0");
        }
        if (denominator.signum() < 0) {
            numerator = numerator.negate();
            denominator = denominator.negate();
        }
        BigInteger gcd = numerator.gcd(denominator);
        this.numerator = numerator.divide(gcd);
        this.denominator = denominator.divide(gcd);
    }

    /// A whole number as a fraction.
    public static Fraction of(long value) {
        return new Fraction(BigInteger.valueOf(value), BigInteger.ONE);
    }

    /// The fraction numerator / denominator, made as small as possible.
    /// @throws ArithmeticException if the denominator is 0
    public static Fraction of(long numerator, long denominator) {
        return new Fraction(BigInteger.valueOf(numerator), BigInteger.valueOf(denominator));
    }

    /// This plus the other one.
    public Fraction add(Fraction other) {
        return new Fraction(numerator.multiply(other.denominator).add(other.numerator.multiply(denominator)),
                denominator.multiply(other.denominator));
    }

    /// This minus the other one.
    public Fraction subtract(Fraction other) {
        return add(other.negate());
    }

    /// This times the other one.
    public Fraction multiply(Fraction other) {
        return new Fraction(numerator.multiply(other.numerator), denominator.multiply(other.denominator));
    }

    /// This divided by the other one.
    /// @throws ArithmeticException if the other one is 0
    public Fraction divide(Fraction other) {
        return new Fraction(numerator.multiply(other.denominator), denominator.multiply(other.numerator));
    }

    /// Minus this fraction.
    public Fraction negate() {
        return new Fraction(numerator.negate(), denominator);
    }

    /// This fraction without its minus sign.
    public Fraction abs() {
        return numerator.signum() < 0 ? negate() : this;
    }

    /// True if the fraction is 0.
    public boolean isZero() {
        return numerator.signum() == 0;
    }

    /// −1, 0 or 1, for a negative, zero or positive fraction.
    public int signum() {
        return numerator.signum();
    }

    /// The number above the line. It has the sign of the fraction.
    public BigInteger numerator() {
        return numerator;
    }

    /// The number below the line. It is always positive.
    public BigInteger denominator() {
        return denominator;
    }

    /// The value as a long, if it is a whole number that fits.
    public long longValueExact() {
        if (!denominator.equals(BigInteger.ONE)) {
            throw new ArithmeticException("This fraction is not a whole number: " + this);
        }
        return numerator.longValueExact();
    }

    /// The value as a double, which may be rounded.
    public double doubleValue() {
        return numerator.doubleValue() / denominator.doubleValue();
    }

    @Override
    public int compareTo(Fraction other) {
        return numerator.multiply(other.denominator).compareTo(other.numerator.multiply(denominator));
    }

    @Override
    public boolean equals(Object object) {
        return object instanceof Fraction other
                && numerator.equals(other.numerator)
                && denominator.equals(other.denominator);
    }

    @Override
    public int hashCode() {
        return Objects.hash(numerator, denominator);
    }

    @Override
    public String toString() {
        return denominator.equals(BigInteger.ONE) ? numerator.toString() : numerator + "/" + denominator;
    }
}
