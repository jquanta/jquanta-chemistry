package vanthoff.chemistry.elements;

import org.djunits.quantity.Duration;
import org.djunits.quantity.Mass;
import org.djunits.util.Constants;

/**
 * One kind of atom of an element: same number of protons, different number of neutrons. Carbon-12 and carbon-14 are both
 * carbon, but carbon-14 is radioactive.
 *
 * A stable isotope has a half-life of infinity. The half-life of a radioactive one is a {@link Duration}, so Java keeps it
 * apart from a mass or a temperature.
 */
public record Isotope(Element element, int massNumber, Duration halfLife) {

    private static final double YEAR_SECONDS = 365.25 * 24 * 3600;

    public Isotope {
        if (element == null) {
            throw new IllegalArgumentException("An isotope needs an element");
        }
        if (massNumber < element.atomicNumber()) {
            throw new IllegalArgumentException("Mass number " + massNumber + " is too small for " + element.symbol());
        }
        if (halfLife == null) {
            throw new IllegalArgumentException("An isotope needs a half-life, or infinity if it is stable");
        }
        if (halfLife.si() <= 0) {
            throw new IllegalArgumentException("A half-life must be more than zero");
        }
    }

    public static Isotope stable(Element element, int massNumber) {
        return new Isotope(element, massNumber, Duration.POSITIVE_INFINITY);
    }

    public static Isotope radioactive(Element element, int massNumber, Duration halfLife) {
        return new Isotope(element, massNumber, halfLife);
    }

    public boolean isStable() {
        return Double.isInfinite(halfLife.si());
    }

    /** The name that chemists write, such as carbon-14. */
    public String label() {
        return element.elementName() + "-" + massNumber;
    }

    /**
     * A school approximation of the mass of one atom: the mass number in grams per mole, divided by Avogadro's number.
     * Real atomic masses are a little different, because of the binding energy.
     */
    public Mass approximateAtomicMass() {
        double kilogramsPerMole = massNumber / 1000.0;
        return Mass.ofSi(kilogramsPerMole / Constants.AVOGADRO.si());
    }

    public static Duration years(double years) {
        return new Duration(years * YEAR_SECONDS, Duration.Unit.s);
    }

    public static Duration days(double days) {
        return new Duration(days, Duration.Unit.day);
    }

    // A few isotopes that school exercises use
    public static final Isotope H_1 = stable(Element.H, 1);
    public static final Isotope H_2 = stable(Element.H, 2);
    public static final Isotope H_3 = radioactive(Element.H, 3, years(12.32));
    public static final Isotope C_12 = stable(Element.C, 12);
    public static final Isotope C_13 = stable(Element.C, 13);
    public static final Isotope C_14 = radioactive(Element.C, 14, years(5730));
    public static final Isotope N_14 = stable(Element.N, 14);
    public static final Isotope O_16 = stable(Element.O, 16);
    public static final Isotope O_18 = stable(Element.O, 18);
    public static final Isotope K_40 = radioactive(Element.K, 40, years(1.248e9));
    public static final Isotope CO_60 = radioactive(Element.Co, 60, years(5.271));
    public static final Isotope SR_90 = radioactive(Element.Sr, 90, years(28.8));
    public static final Isotope I_131 = radioactive(Element.I, 131, days(8.02));
    public static final Isotope RN_222 = radioactive(Element.Rn, 222, days(3.82));
    public static final Isotope RA_226 = radioactive(Element.Ra, 226, years(1600));
    public static final Isotope U_235 = radioactive(Element.U, 235, years(7.04e8));
    public static final Isotope U_238 = radioactive(Element.U, 238, years(4.468e9));
    public static final Isotope PU_239 = radioactive(Element.Pu, 239, years(24110));

    @Override
    public String toString() {
        return label();
    }
}
