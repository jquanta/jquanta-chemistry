package vanthoff.chemistry.elements;

import org.djunits.quantity.Density;
import org.djunits.quantity.Temperature;
import org.djunits.quantity.TemperatureDifference;
import vanthoff.chemistry.internal.AbsoluteZero;
import vanthoff.chemistry.quantities.MolarMass;

import java.util.Arrays;
import java.util.Locale;

import static java.lang.Double.NaN;

/**
 * The 118 chemical elements, with the numbers that school chemistry needs.
 *
 * Atomic weights are the conventional values of IUPAC and CIAAW. For elements without a standard atomic weight,
 * the mass number of the most stable isotope is used. Densities of gases are at 0 degrees Celsius and 1 atmosphere.
 * Melting and boiling points are at 1 atmosphere, where they are known. Electronegativity is the Pauling scale.
 *
 * A property that we do not know throws an error, instead of giving a made-up number.
 */
public enum Element {

    // atomic weight, density in g/cm3, melting and boiling point in degrees Celsius, Pauling electronegativity
    H(1, "hydrogen", 1, 1, ElementCategory.NONMETAL, 1.008, 8.988e-05, -259.16, -252.879, 2.2, new int[] {1, -1}),
    He(2, "helium", 18, 1, ElementCategory.NOBLE_GAS, 4.0026, 0.0001785, -272.2, -268.93, NaN, new int[0]),
    Li(3, "lithium", 1, 2, ElementCategory.ALKALI_METAL, 6.94, 0.534, 180.5, 1342, 0.98, new int[] {1}),
    Be(4, "beryllium", 2, 2, ElementCategory.ALKALINE_EARTH_METAL, 9.0122, 1.85, 1287, 2469, 1.57, new int[] {2}),
    B(5, "boron", 13, 2, ElementCategory.METALLOID, 10.81, 2.34, 2076, 3927, 2.04, new int[] {3}),
    C(6, "carbon", 14, 2, ElementCategory.NONMETAL, 12.011, 2.267, 3550, 4827, 2.55, new int[] {4, 2, -4}),
    N(7, "nitrogen", 15, 2, ElementCategory.NONMETAL, 14.007, 0.0012506, -210, -195.795, 3.04, new int[] {-3, 3, 5, 4, 2}),
    O(8, "oxygen", 16, 2, ElementCategory.NONMETAL, 15.999, 0.001429, -218.79, -182.962, 3.44, new int[] {-2}),
    F(9, "fluorine", 17, 2, ElementCategory.HALOGEN, 18.998, 0.001696, -219.67, -188.11, 3.98, new int[] {-1}),
    Ne(10, "neon", 18, 2, ElementCategory.NOBLE_GAS, 20.18, 0.0008999, -248.59, -246.046, NaN, new int[0]),
    Na(11, "sodium", 1, 3, ElementCategory.ALKALI_METAL, 22.99, 0.968, 97.794, 882.94, 0.93, new int[] {1}),
    Mg(12, "magnesium", 2, 3, ElementCategory.ALKALINE_EARTH_METAL, 24.305, 1.738, 650, 1090, 1.31, new int[] {2}),
    Al(13, "aluminium", 13, 3, ElementCategory.POST_TRANSITION_METAL, 26.982, 2.7, 660.32, 2519, 1.61, new int[] {3}),
    Si(14, "silicon", 14, 3, ElementCategory.METALLOID, 28.085, 2.3296, 1414, 3265, 1.9, new int[] {4, -4}),
    P(15, "phosphorus", 15, 3, ElementCategory.NONMETAL, 30.974, 1.823, 44.15, 280.5, 2.19, new int[] {5, 3, -3}),
    S(16, "sulfur", 16, 3, ElementCategory.NONMETAL, 32.06, 2.067, 115.21, 444.61, 2.58, new int[] {6, 4, -2}),
    Cl(17, "chlorine", 17, 3, ElementCategory.HALOGEN, 35.45, 0.003214, -101.5, -34.04, 3.16, new int[] {-1, 1, 3, 5, 7}),
    Ar(18, "argon", 18, 3, ElementCategory.NOBLE_GAS, 39.948, 0.0017837, -189.34, -185.848, NaN, new int[0]),
    K(19, "potassium", 1, 4, ElementCategory.ALKALI_METAL, 39.098, 0.862, 63.5, 759, 0.82, new int[] {1}),
    Ca(20, "calcium", 2, 4, ElementCategory.ALKALINE_EARTH_METAL, 40.078, 1.54, 842, 1484, 1.0, new int[] {2}),
    Sc(21, "scandium", 3, 4, ElementCategory.TRANSITION_METAL, 44.956, 2.985, 1541, 2836, 1.36, new int[] {3}),
    Ti(22, "titanium", 4, 4, ElementCategory.TRANSITION_METAL, 47.867, 4.506, 1668, 3287, 1.54, new int[] {4, 3}),
    V(23, "vanadium", 5, 4, ElementCategory.TRANSITION_METAL, 50.942, 6.11, 1910, 3407, 1.63, new int[] {5, 4, 3, 2}),
    Cr(24, "chromium", 6, 4, ElementCategory.TRANSITION_METAL, 51.996, 7.15, 1907, 2671, 1.66, new int[] {3, 6, 2}),
    Mn(25, "manganese", 7, 4, ElementCategory.TRANSITION_METAL, 54.938, 7.44, 1246, 2061, 1.55, new int[] {2, 4, 7, 3}),
    Fe(26, "iron", 8, 4, ElementCategory.TRANSITION_METAL, 55.845, 7.874, 1538, 2862, 1.83, new int[] {3, 2}),
    Co(27, "cobalt", 9, 4, ElementCategory.TRANSITION_METAL, 58.933, 8.9, 1495, 2927, 1.88, new int[] {2, 3}),
    Ni(28, "nickel", 10, 4, ElementCategory.TRANSITION_METAL, 58.693, 8.908, 1455, 2913, 1.91, new int[] {2, 3}),
    Cu(29, "copper", 11, 4, ElementCategory.TRANSITION_METAL, 63.546, 8.96, 1084.62, 2562, 1.9, new int[] {2, 1}),
    Zn(30, "zinc", 12, 4, ElementCategory.TRANSITION_METAL, 65.38, 7.134, 419.53, 907, 1.65, new int[] {2}),
    Ga(31, "gallium", 13, 4, ElementCategory.POST_TRANSITION_METAL, 69.723, 5.91, 29.7646, 2229, 1.81, new int[] {3}),
    Ge(32, "germanium", 14, 4, ElementCategory.METALLOID, 72.63, 5.323, 938.25, 2833, 2.01, new int[] {4, 2}),
    As(33, "arsenic", 15, 4, ElementCategory.METALLOID, 74.922, 5.727, 817, 614, 2.18, new int[] {3, 5, -3}),
    Se(34, "selenium", 16, 4, ElementCategory.NONMETAL, 78.971, 4.809, 221, 685, 2.55, new int[] {4, 6, -2}),
    Br(35, "bromine", 17, 4, ElementCategory.HALOGEN, 79.904, 3.1028, -7.2, 58.8, 2.96, new int[] {-1, 1, 5}),
    Kr(36, "krypton", 18, 4, ElementCategory.NOBLE_GAS, 83.798, 0.003733, -157.37, -153.415, 3.0, new int[] {2}),
    Rb(37, "rubidium", 1, 5, ElementCategory.ALKALI_METAL, 85.468, 1.532, 39.3, 688, 0.82, new int[] {1}),
    Sr(38, "strontium", 2, 5, ElementCategory.ALKALINE_EARTH_METAL, 87.62, 2.64, 777, 1377, 0.95, new int[] {2}),
    Y(39, "yttrium", 3, 5, ElementCategory.TRANSITION_METAL, 88.906, 4.472, 1526, 3336, 1.22, new int[] {3}),
    Zr(40, "zirconium", 4, 5, ElementCategory.TRANSITION_METAL, 91.224, 6.52, 1855, 4409, 1.33, new int[] {4}),
    Nb(41, "niobium", 5, 5, ElementCategory.TRANSITION_METAL, 92.906, 8.57, 2477, 4744, 1.6, new int[] {5, 3}),
    Mo(42, "molybdenum", 6, 5, ElementCategory.TRANSITION_METAL, 95.95, 10.28, 2623, 4639, 2.16, new int[] {6, 4}),
    Tc(43, "technetium", 7, 5, ElementCategory.TRANSITION_METAL, 97, 11.5, 2157, 4265, 1.9, new int[] {7, 4}),
    Ru(44, "ruthenium", 8, 5, ElementCategory.TRANSITION_METAL, 101.07, 12.37, 2334, 4150, 2.2, new int[] {3, 4}),
    Rh(45, "rhodium", 9, 5, ElementCategory.TRANSITION_METAL, 102.91, 12.41, 1964, 3695, 2.28, new int[] {3}),
    Pd(46, "palladium", 10, 5, ElementCategory.TRANSITION_METAL, 106.42, 12.023, 1554.9, 2963, 2.2, new int[] {2, 4}),
    Ag(47, "silver", 11, 5, ElementCategory.TRANSITION_METAL, 107.87, 10.49, 961.78, 2162, 1.93, new int[] {1}),
    Cd(48, "cadmium", 12, 5, ElementCategory.TRANSITION_METAL, 112.41, 8.65, 321.07, 767, 1.69, new int[] {2}),
    In(49, "indium", 13, 5, ElementCategory.POST_TRANSITION_METAL, 114.82, 7.31, 156.6, 2072, 1.78, new int[] {3}),
    Sn(50, "tin", 14, 5, ElementCategory.POST_TRANSITION_METAL, 118.71, 7.287, 231.93, 2602, 1.96, new int[] {4, 2}),
    Sb(51, "antimony", 15, 5, ElementCategory.METALLOID, 121.76, 6.697, 630.63, 1587, 2.05, new int[] {3, 5, -3}),
    Te(52, "tellurium", 16, 5, ElementCategory.METALLOID, 127.6, 6.24, 449.51, 988, 2.1, new int[] {4, 6, -2}),
    I(53, "iodine", 17, 5, ElementCategory.HALOGEN, 126.9, 4.933, 113.7, 184.3, 2.66, new int[] {-1, 1, 5, 7}),
    Xe(54, "xenon", 18, 5, ElementCategory.NOBLE_GAS, 131.29, 0.005887, -111.75, -108.099, 2.6, new int[] {2, 4, 6}),
    Cs(55, "caesium", 1, 6, ElementCategory.ALKALI_METAL, 132.91, 1.873, 28.5, 671, 0.79, new int[] {1}),
    Ba(56, "barium", 2, 6, ElementCategory.ALKALINE_EARTH_METAL, 137.33, 3.51, 727, 1845, 0.89, new int[] {2}),
    La(57, "lanthanum", 3, 6, ElementCategory.LANTHANIDE, 138.91, 6.162, 920, 3464, 1.1, new int[] {3}),
    Ce(58, "cerium", 3, 6, ElementCategory.LANTHANIDE, 140.12, 6.77, 795, 3443, 1.12, new int[] {3, 4}),
    Pr(59, "praseodymium", 3, 6, ElementCategory.LANTHANIDE, 140.91, 6.77, 935, 3520, 1.13, new int[] {3}),
    Nd(60, "neodymium", 3, 6, ElementCategory.LANTHANIDE, 144.24, 7.01, 1024, 3074, 1.14, new int[] {3}),
    Pm(61, "promethium", 3, 6, ElementCategory.LANTHANIDE, 145, 7.26, 1042, 3000, 1.13, new int[] {3}),
    Sm(62, "samarium", 3, 6, ElementCategory.LANTHANIDE, 150.36, 7.52, 1072, 1794, 1.17, new int[] {3, 2}),
    Eu(63, "europium", 3, 6, ElementCategory.LANTHANIDE, 151.96, 5.244, 826, 1529, 1.2, new int[] {3, 2}),
    Gd(64, "gadolinium", 3, 6, ElementCategory.LANTHANIDE, 157.25, 7.9, 1312, 3273, 1.2, new int[] {3}),
    Tb(65, "terbium", 3, 6, ElementCategory.LANTHANIDE, 158.93, 8.23, 1356, 3230, 1.2, new int[] {3, 4}),
    Dy(66, "dysprosium", 3, 6, ElementCategory.LANTHANIDE, 162.5, 8.54, 1407, 2567, 1.22, new int[] {3}),
    Ho(67, "holmium", 3, 6, ElementCategory.LANTHANIDE, 164.93, 8.79, 1461, 2720, 1.23, new int[] {3}),
    Er(68, "erbium", 3, 6, ElementCategory.LANTHANIDE, 167.26, 9.066, 1529, 2868, 1.24, new int[] {3}),
    Tm(69, "thulium", 3, 6, ElementCategory.LANTHANIDE, 168.93, 9.32, 1545, 1950, 1.25, new int[] {3}),
    Yb(70, "ytterbium", 3, 6, ElementCategory.LANTHANIDE, 173.05, 6.9, 824, 1196, 1.1, new int[] {3, 2}),
    Lu(71, "lutetium", 3, 6, ElementCategory.LANTHANIDE, 174.97, 9.841, 1652, 3402, 1.27, new int[] {3}),
    Hf(72, "hafnium", 4, 6, ElementCategory.TRANSITION_METAL, 178.49, 13.31, 2233, 4603, 1.3, new int[] {4}),
    Ta(73, "tantalum", 5, 6, ElementCategory.TRANSITION_METAL, 180.95, 16.69, 3017, 5458, 1.5, new int[] {5}),
    W(74, "tungsten", 6, 6, ElementCategory.TRANSITION_METAL, 183.84, 19.25, 3422, 5555, 2.36, new int[] {6, 4}),
    Re(75, "rhenium", 7, 6, ElementCategory.TRANSITION_METAL, 186.21, 21.02, 3186, 5596, 1.9, new int[] {4, 7}),
    Os(76, "osmium", 8, 6, ElementCategory.TRANSITION_METAL, 190.23, 22.59, 3033, 5012, 2.2, new int[] {4, 8}),
    Ir(77, "iridium", 9, 6, ElementCategory.TRANSITION_METAL, 192.22, 22.56, 2446, 4428, 2.2, new int[] {4, 3}),
    Pt(78, "platinum", 10, 6, ElementCategory.TRANSITION_METAL, 195.08, 21.45, 1768.3, 3825, 2.28, new int[] {4, 2}),
    Au(79, "gold", 11, 6, ElementCategory.TRANSITION_METAL, 196.97, 19.3, 1064.18, 2856, 2.54, new int[] {3, 1}),
    Hg(80, "mercury", 12, 6, ElementCategory.TRANSITION_METAL, 200.59, 13.534, -38.829, 356.73, 2.0, new int[] {2, 1}),
    Tl(81, "thallium", 13, 6, ElementCategory.POST_TRANSITION_METAL, 204.38, 11.85, 304, 1473, 1.62, new int[] {1, 3}),
    Pb(82, "lead", 14, 6, ElementCategory.POST_TRANSITION_METAL, 207.2, 11.34, 327.46, 1749, 2.33, new int[] {2, 4}),
    Bi(83, "bismuth", 15, 6, ElementCategory.POST_TRANSITION_METAL, 208.98, 9.78, 271.5, 1564, 2.02, new int[] {3, 5}),
    Po(84, "polonium", 16, 6, ElementCategory.POST_TRANSITION_METAL, 209, 9.196, 254, 962, 2.0, new int[] {4, 2}),
    At(85, "astatine", 17, 6, ElementCategory.HALOGEN, 210, NaN, 302, 337, 2.2, new int[] {-1, 1}),
    Rn(86, "radon", 18, 6, ElementCategory.NOBLE_GAS, 222, 0.00973, -71, -61.7, 2.2, new int[] {2}),
    Fr(87, "francium", 1, 7, ElementCategory.ALKALI_METAL, 223, NaN, 27, 677, 0.7, new int[] {1}),
    Ra(88, "radium", 2, 7, ElementCategory.ALKALINE_EARTH_METAL, 226, 5.5, 700, 1737, 0.9, new int[] {2}),
    Ac(89, "actinium", 3, 7, ElementCategory.ACTINIDE, 227, 10.07, 1050, 3200, 1.1, new int[] {3}),
    Th(90, "thorium", 3, 7, ElementCategory.ACTINIDE, 232.04, 11.72, 1750, 4788, 1.3, new int[] {4}),
    Pa(91, "protactinium", 3, 7, ElementCategory.ACTINIDE, 231.04, 15.37, 1568, 4027, 1.5, new int[] {5, 4}),
    U(92, "uranium", 3, 7, ElementCategory.ACTINIDE, 238.03, 19.1, 1135, 4131, 1.38, new int[] {6, 4}),
    Np(93, "neptunium", 3, 7, ElementCategory.ACTINIDE, 237, 20.45, 644, 3902, 1.36, new int[] {5, 4}),
    Pu(94, "plutonium", 3, 7, ElementCategory.ACTINIDE, 244, 19.84, 639.4, 3228, 1.28, new int[] {4, 6}),
    Am(95, "americium", 3, 7, ElementCategory.ACTINIDE, 243, 13.69, 1176, 2607, 1.13, new int[] {3}),
    Cm(96, "curium", 3, 7, ElementCategory.ACTINIDE, 247, 13.51, 1340, 3110, 1.28, new int[] {3}),
    Bk(97, "berkelium", 3, 7, ElementCategory.ACTINIDE, 247, 14.79, 986, 2627, 1.3, new int[] {3, 4}),
    Cf(98, "californium", 3, 7, ElementCategory.ACTINIDE, 251, 15.1, 900, 1470, 1.3, new int[] {3}),
    Es(99, "einsteinium", 3, 7, ElementCategory.ACTINIDE, 252, 8.84, 860, NaN, 1.3, new int[] {3}),
    Fm(100, "fermium", 3, 7, ElementCategory.ACTINIDE, 257, NaN, 1527, NaN, 1.3, new int[] {3}),
    Md(101, "mendelevium", 3, 7, ElementCategory.ACTINIDE, 258, NaN, 827, NaN, 1.3, new int[] {3, 2}),
    No(102, "nobelium", 3, 7, ElementCategory.ACTINIDE, 259, NaN, 827, NaN, 1.3, new int[] {2, 3}),
    Lr(103, "lawrencium", 3, 7, ElementCategory.ACTINIDE, 266, NaN, 1627, NaN, 1.3, new int[] {3}),
    Rf(104, "rutherfordium", 4, 7, ElementCategory.TRANSITION_METAL, 267, NaN, NaN, NaN, NaN, new int[] {4}),
    Db(105, "dubnium", 5, 7, ElementCategory.TRANSITION_METAL, 268, NaN, NaN, NaN, NaN, new int[] {5}),
    Sg(106, "seaborgium", 6, 7, ElementCategory.TRANSITION_METAL, 269, NaN, NaN, NaN, NaN, new int[] {6}),
    Bh(107, "bohrium", 7, 7, ElementCategory.TRANSITION_METAL, 270, NaN, NaN, NaN, NaN, new int[] {7}),
    Hs(108, "hassium", 8, 7, ElementCategory.TRANSITION_METAL, 269, NaN, NaN, NaN, NaN, new int[] {8}),
    Mt(109, "meitnerium", 9, 7, ElementCategory.UNKNOWN, 278, NaN, NaN, NaN, NaN, new int[0]),
    Ds(110, "darmstadtium", 10, 7, ElementCategory.UNKNOWN, 281, NaN, NaN, NaN, NaN, new int[0]),
    Rg(111, "roentgenium", 11, 7, ElementCategory.UNKNOWN, 282, NaN, NaN, NaN, NaN, new int[0]),
    Cn(112, "copernicium", 12, 7, ElementCategory.TRANSITION_METAL, 285, NaN, NaN, NaN, NaN, new int[] {2}),
    Nh(113, "nihonium", 13, 7, ElementCategory.UNKNOWN, 286, NaN, NaN, NaN, NaN, new int[0]),
    Fl(114, "flerovium", 14, 7, ElementCategory.UNKNOWN, 289, NaN, NaN, NaN, NaN, new int[0]),
    Mc(115, "moscovium", 15, 7, ElementCategory.UNKNOWN, 290, NaN, NaN, NaN, NaN, new int[0]),
    Lv(116, "livermorium", 16, 7, ElementCategory.UNKNOWN, 293, NaN, NaN, NaN, NaN, new int[0]),
    Ts(117, "tennessine", 17, 7, ElementCategory.UNKNOWN, 294, NaN, NaN, NaN, NaN, new int[0]),
    Og(118, "oganesson", 18, 7, ElementCategory.UNKNOWN, 294, NaN, NaN, NaN, NaN, new int[0]);

    private final int atomicNumber;
    private final String elementName;
    private final int group;
    private final int period;
    private final ElementCategory category;
    private final double atomicWeight;
    private final double density;
    private final double meltingPoint;
    private final double boilingPoint;
    private final double electronegativity;
    private final int[] oxidationStates;

    Element(int atomicNumber, String elementName, int group, int period, ElementCategory category,
            double atomicWeight, double density, double meltingPoint, double boilingPoint,
            double electronegativity, int[] oxidationStates) {
        this.atomicNumber = atomicNumber;
        this.elementName = elementName;
        this.group = group;
        this.period = period;
        this.category = category;
        this.atomicWeight = atomicWeight;
        this.density = density;
        this.meltingPoint = meltingPoint;
        this.boilingPoint = boilingPoint;
        this.electronegativity = electronegativity;
        this.oxidationStates = oxidationStates;
    }

    /** The number of protons in the nucleus: 1 for hydrogen, 6 for carbon, 26 for iron. */
    public int atomicNumber() {
        return atomicNumber;
    }

    /** The short name on the periodic table, such as Fe. */
    public String symbol() {
        return name();
    }

    /** The English name, such as iron. */
    public String elementName() {
        return elementName;
    }

    /** The column of the periodic table, from 1 to 18. Lanthanides and actinides are stored as group 3. */
    public int group() {
        return group;
    }

    /** The row of the periodic table, from 1 to 7. */
    public int period() {
        return period;
    }

    public ElementCategory category() {
        return category;
    }

    /** How heavy one mole of atoms is. */
    public MolarMass molarMass() {
        return MolarMass.ofGramsPerMole(atomicWeight);
    }

    /** The conventional atomic weight, in grams per mole. */
    public double atomicWeight() {
        return atomicWeight;
    }

    /** How heavy one cubic meter is. Gases are at 0 degrees Celsius and 1 atmosphere. */
    public Density density() {
        return new Density(known(density, "density") * 1000, Density.Unit.kg_m3);
    }

    public boolean hasDensity() {
        return !Double.isNaN(density);
    }

    public Temperature meltingPoint() {
        return new Temperature(known(meltingPoint, "melting point"), Temperature.Unit.degC);
    }

    public boolean hasMeltingPoint() {
        return !Double.isNaN(meltingPoint);
    }

    /**
     * How far the melting point is above absolute zero. A chart can plot this, because 0 kelvin really is zero.
     * A chart cannot plot a {@link Temperature} itself: 20 degrees Celsius is not twice as warm as 10.
     */
    public TemperatureDifference meltingPointAboveAbsoluteZero() {
        return AbsoluteZero.distanceTo(meltingPoint());
    }

    public Temperature boilingPoint() {
        return new Temperature(known(boilingPoint, "boiling point"), Temperature.Unit.degC);
    }

    public boolean hasBoilingPoint() {
        return !Double.isNaN(boilingPoint);
    }

    /** How far the boiling point is above absolute zero, so that a chart can plot it. */
    public TemperatureDifference boilingPointAboveAbsoluteZero() {
        return AbsoluteZero.distanceTo(boilingPoint());
    }

    /** Pauling electronegativity. Noble gases of period 1 to 3 have none in our table. */
    public double electronegativity() {
        return known(electronegativity, "electronegativity");
    }

    public boolean hasElectronegativity() {
        return !Double.isNaN(electronegativity);
    }

    /** The oxidation states that this element often has, such as +2 and +3 for iron. */
    public int[] oxidationStates() {
        return Arrays.copyOf(oxidationStates, oxidationStates.length);
    }

    public boolean isMetal() {
        return category.isMetal();
    }

    /** True if the element is liquid at this temperature, at 1 atmosphere. */
    public boolean isLiquidAt(Temperature temperature) {
        if (!hasMeltingPoint() || !hasBoilingPoint()) {
            return false;
        }
        double kelvin = AbsoluteZero.distanceTo(temperature).si();
        double melting = AbsoluteZero.distanceTo(meltingPoint()).si();
        double boiling = AbsoluteZero.distanceTo(boilingPoint()).si();
        return melting <= kelvin && kelvin < boiling;
    }

    public static Element byAtomicNumber(int atomicNumber) {
        if (atomicNumber < 1 || atomicNumber > 118) {
            throw new IllegalArgumentException("There is no element with atomic number " + atomicNumber);
        }
        return values()[atomicNumber - 1];
    }

    public static Element bySymbol(String symbol) {
        if (symbol == null || symbol.isBlank()) {
            throw new IllegalArgumentException("An element symbol cannot be empty");
        }
        String cleaned = symbol.trim();
        String normalized = cleaned.substring(0, 1).toUpperCase(Locale.ROOT)
                + cleaned.substring(1).toLowerCase(Locale.ROOT);
        try {
            return Element.valueOf(normalized);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Unknown element symbol: " + symbol);
        }
    }

    private double known(double value, String property) {
        if (Double.isNaN(value)) {
            throw new IllegalStateException("We don't have the " + property + " of " + elementName);
        }
        return value;
    }

    @Override
    public String toString() {
        return elementName;
    }
}
