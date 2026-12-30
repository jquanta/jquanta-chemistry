package jquanta.chemistry.elements;

import org.djunits.quantity.Duration;
import org.djunits.quantity.Mass;
import org.djunits.util.Constants;

/// One kind of atom of an element: same number of protons, different number of neutrons. Carbon-12 and carbon-14 are both
/// carbon, but carbon-14 is radioactive.
///
/// A stable isotope has a half-life of infinity. The half-life of a radioactive one is a [Duration], so Java keeps it
/// apart from a mass or a temperature. The half-lives below are the commonly cited values.
public record Isotope(Element element, int massNumber, Duration halfLife) {

    private static final double YEAR_SECONDS = 365.25 * 24 * 3600;

    /// Checks the parts of the isotope.
    /// @throws IllegalArgumentException if the mass number is smaller than the atomic number, or the half-life is missing
    /// or not more than zero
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

    /// An isotope that does not decay, such as carbon-12.
    public static Isotope stable(Element element, int massNumber) {
        return new Isotope(element, massNumber, Duration.POSITIVE_INFINITY);
    }

    /// An isotope that decays with this half-life, such as carbon-14 with 5730 years.
    public static Isotope radioactive(Element element, int massNumber, Duration halfLife) {
        return new Isotope(element, massNumber, halfLife);
    }

    /// True if the isotope does not decay.
    public boolean isStable() {
        return Double.isInfinite(halfLife.si());
    }

    /// The name that chemists write, such as carbon-14.
    public String label() {
        return element.elementName() + "-" + massNumber;
    }

    /// A school approximation of the mass of one atom: the mass number in grams per mole, divided by Avogadro's number.
    /// Real atomic masses are a little different, because of the binding energy.
    public Mass approximateAtomicMass() {
        double kilogramsPerMole = massNumber / 1000.0;
        return Mass.ofSi(kilogramsPerMole / Constants.AVOGADRO.si());
    }

    /// A half-life in years. One year is 365.25 days.
    public static Duration years(double years) {
        return new Duration(years * YEAR_SECONDS, Duration.Unit.s);
    }

    /// A half-life in days.
    public static Duration days(double days) {
        return new Duration(days, Duration.Unit.day);
    }

    // A few isotopes that school exercises use
    /// Hydrogen-1, normal hydrogen. Stable.
    public static final Isotope H_1 = stable(Element.H, 1);
    /// Hydrogen-2, deuterium, in heavy water. Stable.
    public static final Isotope H_2 = stable(Element.H, 2);
    /// Hydrogen-3, tritium. Half-life 12.32 years.
    public static final Isotope H_3 = radioactive(Element.H, 3, years(12.32));
    /// Carbon-12, almost all carbon. Stable.
    public static final Isotope C_12 = stable(Element.C, 12);
    /// Carbon-13. Stable.
    public static final Isotope C_13 = stable(Element.C, 13);
    /// Carbon-14, used to find the age of old wood and bones. Half-life 5730 years.
    public static final Isotope C_14 = radioactive(Element.C, 14, years(5730));
    /// Nitrogen-14. Stable.
    public static final Isotope N_14 = stable(Element.N, 14);
    /// Oxygen-16, almost all oxygen. Stable.
    public static final Isotope O_16 = stable(Element.O, 16);
    /// Oxygen-18. Stable.
    public static final Isotope O_18 = stable(Element.O, 18);
    /// Potassium-40, in bananas and in your body. Half-life 1.248 billion years.
    public static final Isotope K_40 = radioactive(Element.K, 40, years(1.248e9));
    /// Cobalt-60, used in hospitals. Half-life 5.271 years.
    public static final Isotope CO_60 = radioactive(Element.Co, 60, years(5.271));
    /// Strontium-90, from nuclear fission. Half-life 28.8 years.
    public static final Isotope SR_90 = radioactive(Element.Sr, 90, years(28.8));
    /// Iodine-131, used in hospitals. Half-life 8.02 days.
    public static final Isotope I_131 = radioactive(Element.I, 131, days(8.02));
    /// Radon-222, a gas that comes out of the ground. Half-life 3.82 days.
    public static final Isotope RN_222 = radioactive(Element.Rn, 222, days(3.82));
    /// Radium-226, found by Marie and Pierre Curie. Half-life 1600 years.
    public static final Isotope RA_226 = radioactive(Element.Ra, 226, years(1600));
    /// Uranium-235, the fuel of nuclear power plants. Half-life 704 million years.
    public static final Isotope U_235 = radioactive(Element.U, 235, years(7.04e8));
    /// Uranium-238, most natural uranium. Half-life 4.468 billion years.
    public static final Isotope U_238 = radioactive(Element.U, 238, years(4.468e9));
    /// Plutonium-239, made from uranium in nuclear power plants. Half-life 24,110 years.
    public static final Isotope PU_239 = radioactive(Element.Pu, 239, years(24110));

    @Override
    public String toString() {
        return label();
    }
}
