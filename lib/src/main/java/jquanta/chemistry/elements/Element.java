package jquanta.chemistry.elements;

import jquanta.chemistry.internal.AbsoluteZero;
import jquanta.chemistry.quantities.MolarMass;
import org.djunits.quantity.Density;
import org.djunits.quantity.Temperature;
import org.djunits.quantity.TemperatureDifference;

import java.util.Arrays;
import java.util.Locale;

import static java.lang.Double.NaN;

/// The 118 chemical elements, with the numbers that school chemistry needs.
///
/// Atomic weights are the conventional values of IUPAC and CIAAW. For elements without a standard atomic weight,
/// the mass number of the most stable isotope is used. Densities of gases are at 0 degrees Celsius and 1 atmosphere.
/// Melting and boiling points are at 1 atmosphere, where they are known. Electronegativity is the Pauling scale.
///
/// A property that we do not know throws an error, instead of giving a made-up number.
public enum Element {

    // atomic weight, density in g/cm3, melting and boiling point in degrees Celsius, Pauling electronegativity
    /// Hydrogen, atomic number 1: a nonmetal.
    H(1, "hydrogen", 1, 1, ElementCategory.NONMETAL, 1.008, 8.988e-05, -259.16, -252.879, 2.2, new int[] {1, -1}),
    /// Helium, atomic number 2: a noble gas.
    He(2, "helium", 18, 1, ElementCategory.NOBLE_GAS, 4.0026, 0.0001785, -272.2, -268.93, NaN, new int[0]),
    /// Lithium, atomic number 3: an alkali metal.
    Li(3, "lithium", 1, 2, ElementCategory.ALKALI_METAL, 6.94, 0.534, 180.5, 1342, 0.98, new int[] {1}),
    /// Beryllium, atomic number 4: an alkaline earth metal.
    Be(4, "beryllium", 2, 2, ElementCategory.ALKALINE_EARTH_METAL, 9.0122, 1.85, 1287, 2469, 1.57, new int[] {2}),
    /// Boron, atomic number 5: a metalloid.
    B(5, "boron", 13, 2, ElementCategory.METALLOID, 10.81, 2.34, 2076, 3927, 2.04, new int[] {3}),
    /// Carbon, atomic number 6: a nonmetal.
    C(6, "carbon", 14, 2, ElementCategory.NONMETAL, 12.011, 2.267, 3550, 4827, 2.55, new int[] {4, 2, -4}),
    /// Nitrogen, atomic number 7: a nonmetal.
    N(7, "nitrogen", 15, 2, ElementCategory.NONMETAL, 14.007, 0.0012506, -210, -195.795, 3.04, new int[] {-3, 3, 5, 4, 2}),
    /// Oxygen, atomic number 8: a nonmetal.
    O(8, "oxygen", 16, 2, ElementCategory.NONMETAL, 15.999, 0.001429, -218.79, -182.962, 3.44, new int[] {-2}),
    /// Fluorine, atomic number 9: a halogen.
    F(9, "fluorine", 17, 2, ElementCategory.HALOGEN, 18.998, 0.001696, -219.67, -188.11, 3.98, new int[] {-1}),
    /// Neon, atomic number 10: a noble gas.
    Ne(10, "neon", 18, 2, ElementCategory.NOBLE_GAS, 20.18, 0.0008999, -248.59, -246.046, NaN, new int[0]),
    /// Sodium, atomic number 11: an alkali metal.
    Na(11, "sodium", 1, 3, ElementCategory.ALKALI_METAL, 22.99, 0.968, 97.794, 882.94, 0.93, new int[] {1}),
    /// Magnesium, atomic number 12: an alkaline earth metal.
    Mg(12, "magnesium", 2, 3, ElementCategory.ALKALINE_EARTH_METAL, 24.305, 1.738, 650, 1090, 1.31, new int[] {2}),
    /// Aluminum, atomic number 13: a post-transition metal.
    Al(13, "aluminum", 13, 3, ElementCategory.POST_TRANSITION_METAL, 26.982, 2.7, 660.32, 2519, 1.61, new int[] {3}),
    /// Silicon, atomic number 14: a metalloid.
    Si(14, "silicon", 14, 3, ElementCategory.METALLOID, 28.085, 2.3296, 1414, 3265, 1.9, new int[] {4, -4}),
    /// Phosphorus, atomic number 15: a nonmetal.
    P(15, "phosphorus", 15, 3, ElementCategory.NONMETAL, 30.974, 1.823, 44.15, 280.5, 2.19, new int[] {5, 3, -3}),
    /// Sulfur, atomic number 16: a nonmetal.
    S(16, "sulfur", 16, 3, ElementCategory.NONMETAL, 32.06, 2.067, 115.21, 444.61, 2.58, new int[] {6, 4, -2}),
    /// Chlorine, atomic number 17: a halogen.
    Cl(17, "chlorine", 17, 3, ElementCategory.HALOGEN, 35.45, 0.003214, -101.5, -34.04, 3.16, new int[] {-1, 1, 3, 5, 7}),
    /// Argon, atomic number 18: a noble gas.
    Ar(18, "argon", 18, 3, ElementCategory.NOBLE_GAS, 39.948, 0.0017837, -189.34, -185.848, NaN, new int[0]),
    /// Potassium, atomic number 19: an alkali metal.
    K(19, "potassium", 1, 4, ElementCategory.ALKALI_METAL, 39.098, 0.862, 63.5, 759, 0.82, new int[] {1}),
    /// Calcium, atomic number 20: an alkaline earth metal.
    Ca(20, "calcium", 2, 4, ElementCategory.ALKALINE_EARTH_METAL, 40.078, 1.54, 842, 1484, 1.0, new int[] {2}),
    /// Scandium, atomic number 21: a transition metal.
    Sc(21, "scandium", 3, 4, ElementCategory.TRANSITION_METAL, 44.956, 2.985, 1541, 2836, 1.36, new int[] {3}),
    /// Titanium, atomic number 22: a transition metal.
    Ti(22, "titanium", 4, 4, ElementCategory.TRANSITION_METAL, 47.867, 4.506, 1668, 3287, 1.54, new int[] {4, 3}),
    /// Vanadium, atomic number 23: a transition metal.
    V(23, "vanadium", 5, 4, ElementCategory.TRANSITION_METAL, 50.942, 6.11, 1910, 3407, 1.63, new int[] {5, 4, 3, 2}),
    /// Chromium, atomic number 24: a transition metal.
    Cr(24, "chromium", 6, 4, ElementCategory.TRANSITION_METAL, 51.996, 7.15, 1907, 2671, 1.66, new int[] {3, 6, 2}),
    /// Manganese, atomic number 25: a transition metal.
    Mn(25, "manganese", 7, 4, ElementCategory.TRANSITION_METAL, 54.938, 7.44, 1246, 2061, 1.55, new int[] {2, 4, 7, 3}),
    /// Iron, atomic number 26: a transition metal.
    Fe(26, "iron", 8, 4, ElementCategory.TRANSITION_METAL, 55.845, 7.874, 1538, 2862, 1.83, new int[] {3, 2}),
    /// Cobalt, atomic number 27: a transition metal.
    Co(27, "cobalt", 9, 4, ElementCategory.TRANSITION_METAL, 58.933, 8.9, 1495, 2927, 1.88, new int[] {2, 3}),
    /// Nickel, atomic number 28: a transition metal.
    Ni(28, "nickel", 10, 4, ElementCategory.TRANSITION_METAL, 58.693, 8.908, 1455, 2913, 1.91, new int[] {2, 3}),
    /// Copper, atomic number 29: a transition metal.
    Cu(29, "copper", 11, 4, ElementCategory.TRANSITION_METAL, 63.546, 8.96, 1084.62, 2562, 1.9, new int[] {2, 1}),
    /// Zinc, atomic number 30: a transition metal.
    Zn(30, "zinc", 12, 4, ElementCategory.TRANSITION_METAL, 65.38, 7.134, 419.53, 907, 1.65, new int[] {2}),
    /// Gallium, atomic number 31: a post-transition metal.
    Ga(31, "gallium", 13, 4, ElementCategory.POST_TRANSITION_METAL, 69.723, 5.91, 29.7646, 2229, 1.81, new int[] {3}),
    /// Germanium, atomic number 32: a metalloid.
    Ge(32, "germanium", 14, 4, ElementCategory.METALLOID, 72.63, 5.323, 938.25, 2833, 2.01, new int[] {4, 2}),
    /// Arsenic, atomic number 33: a metalloid.
    As(33, "arsenic", 15, 4, ElementCategory.METALLOID, 74.922, 5.727, 817, 614, 2.18, new int[] {3, 5, -3}),
    /// Selenium, atomic number 34: a nonmetal.
    Se(34, "selenium", 16, 4, ElementCategory.NONMETAL, 78.971, 4.809, 221, 685, 2.55, new int[] {4, 6, -2}),
    /// Bromine, atomic number 35: a halogen.
    Br(35, "bromine", 17, 4, ElementCategory.HALOGEN, 79.904, 3.1028, -7.2, 58.8, 2.96, new int[] {-1, 1, 5}),
    /// Krypton, atomic number 36: a noble gas.
    Kr(36, "krypton", 18, 4, ElementCategory.NOBLE_GAS, 83.798, 0.003733, -157.37, -153.415, 3.0, new int[] {2}),
    /// Rubidium, atomic number 37: an alkali metal.
    Rb(37, "rubidium", 1, 5, ElementCategory.ALKALI_METAL, 85.468, 1.532, 39.3, 688, 0.82, new int[] {1}),
    /// Strontium, atomic number 38: an alkaline earth metal.
    Sr(38, "strontium", 2, 5, ElementCategory.ALKALINE_EARTH_METAL, 87.62, 2.64, 777, 1377, 0.95, new int[] {2}),
    /// Yttrium, atomic number 39: a transition metal.
    Y(39, "yttrium", 3, 5, ElementCategory.TRANSITION_METAL, 88.906, 4.472, 1526, 3336, 1.22, new int[] {3}),
    /// Zirconium, atomic number 40: a transition metal.
    Zr(40, "zirconium", 4, 5, ElementCategory.TRANSITION_METAL, 91.224, 6.52, 1855, 4409, 1.33, new int[] {4}),
    /// Niobium, atomic number 41: a transition metal.
    Nb(41, "niobium", 5, 5, ElementCategory.TRANSITION_METAL, 92.906, 8.57, 2477, 4744, 1.6, new int[] {5, 3}),
    /// Molybdenum, atomic number 42: a transition metal.
    Mo(42, "molybdenum", 6, 5, ElementCategory.TRANSITION_METAL, 95.95, 10.28, 2623, 4639, 2.16, new int[] {6, 4}),
    /// Technetium, atomic number 43: a transition metal.
    Tc(43, "technetium", 7, 5, ElementCategory.TRANSITION_METAL, 97, 11.5, 2157, 4265, 1.9, new int[] {7, 4}),
    /// Ruthenium, atomic number 44: a transition metal.
    Ru(44, "ruthenium", 8, 5, ElementCategory.TRANSITION_METAL, 101.07, 12.37, 2334, 4150, 2.2, new int[] {3, 4}),
    /// Rhodium, atomic number 45: a transition metal.
    Rh(45, "rhodium", 9, 5, ElementCategory.TRANSITION_METAL, 102.91, 12.41, 1964, 3695, 2.28, new int[] {3}),
    /// Palladium, atomic number 46: a transition metal.
    Pd(46, "palladium", 10, 5, ElementCategory.TRANSITION_METAL, 106.42, 12.023, 1554.9, 2963, 2.2, new int[] {2, 4}),
    /// Silver, atomic number 47: a transition metal.
    Ag(47, "silver", 11, 5, ElementCategory.TRANSITION_METAL, 107.87, 10.49, 961.78, 2162, 1.93, new int[] {1}),
    /// Cadmium, atomic number 48: a transition metal.
    Cd(48, "cadmium", 12, 5, ElementCategory.TRANSITION_METAL, 112.41, 8.65, 321.07, 767, 1.69, new int[] {2}),
    /// Indium, atomic number 49: a post-transition metal.
    In(49, "indium", 13, 5, ElementCategory.POST_TRANSITION_METAL, 114.82, 7.31, 156.6, 2072, 1.78, new int[] {3}),
    /// Tin, atomic number 50: a post-transition metal.
    Sn(50, "tin", 14, 5, ElementCategory.POST_TRANSITION_METAL, 118.71, 7.287, 231.93, 2602, 1.96, new int[] {4, 2}),
    /// Antimony, atomic number 51: a metalloid.
    Sb(51, "antimony", 15, 5, ElementCategory.METALLOID, 121.76, 6.697, 630.63, 1587, 2.05, new int[] {3, 5, -3}),
    /// Tellurium, atomic number 52: a metalloid.
    Te(52, "tellurium", 16, 5, ElementCategory.METALLOID, 127.6, 6.24, 449.51, 988, 2.1, new int[] {4, 6, -2}),
    /// Iodine, atomic number 53: a halogen.
    I(53, "iodine", 17, 5, ElementCategory.HALOGEN, 126.9, 4.933, 113.7, 184.3, 2.66, new int[] {-1, 1, 5, 7}),
    /// Xenon, atomic number 54: a noble gas.
    Xe(54, "xenon", 18, 5, ElementCategory.NOBLE_GAS, 131.29, 0.005887, -111.75, -108.099, 2.6, new int[] {2, 4, 6}),
    /// Caesium, atomic number 55: an alkali metal.
    Cs(55, "caesium", 1, 6, ElementCategory.ALKALI_METAL, 132.91, 1.873, 28.5, 671, 0.79, new int[] {1}),
    /// Barium, atomic number 56: an alkaline earth metal.
    Ba(56, "barium", 2, 6, ElementCategory.ALKALINE_EARTH_METAL, 137.33, 3.51, 727, 1845, 0.89, new int[] {2}),
    /// Lanthanum, atomic number 57: a lanthanide.
    La(57, "lanthanum", 3, 6, ElementCategory.LANTHANIDE, 138.91, 6.162, 920, 3464, 1.1, new int[] {3}),
    /// Cerium, atomic number 58: a lanthanide.
    Ce(58, "cerium", 3, 6, ElementCategory.LANTHANIDE, 140.12, 6.77, 795, 3443, 1.12, new int[] {3, 4}),
    /// Praseodymium, atomic number 59: a lanthanide.
    Pr(59, "praseodymium", 3, 6, ElementCategory.LANTHANIDE, 140.91, 6.77, 935, 3520, 1.13, new int[] {3}),
    /// Neodymium, atomic number 60: a lanthanide.
    Nd(60, "neodymium", 3, 6, ElementCategory.LANTHANIDE, 144.24, 7.01, 1024, 3074, 1.14, new int[] {3}),
    /// Promethium, atomic number 61: a lanthanide.
    Pm(61, "promethium", 3, 6, ElementCategory.LANTHANIDE, 145, 7.26, 1042, 3000, 1.13, new int[] {3}),
    /// Samarium, atomic number 62: a lanthanide.
    Sm(62, "samarium", 3, 6, ElementCategory.LANTHANIDE, 150.36, 7.52, 1072, 1794, 1.17, new int[] {3, 2}),
    /// Europium, atomic number 63: a lanthanide.
    Eu(63, "europium", 3, 6, ElementCategory.LANTHANIDE, 151.96, 5.244, 826, 1529, 1.2, new int[] {3, 2}),
    /// Gadolinium, atomic number 64: a lanthanide.
    Gd(64, "gadolinium", 3, 6, ElementCategory.LANTHANIDE, 157.25, 7.9, 1312, 3273, 1.2, new int[] {3}),
    /// Terbium, atomic number 65: a lanthanide.
    Tb(65, "terbium", 3, 6, ElementCategory.LANTHANIDE, 158.93, 8.23, 1356, 3230, 1.2, new int[] {3, 4}),
    /// Dysprosium, atomic number 66: a lanthanide.
    Dy(66, "dysprosium", 3, 6, ElementCategory.LANTHANIDE, 162.5, 8.54, 1407, 2567, 1.22, new int[] {3}),
    /// Holmium, atomic number 67: a lanthanide.
    Ho(67, "holmium", 3, 6, ElementCategory.LANTHANIDE, 164.93, 8.79, 1461, 2720, 1.23, new int[] {3}),
    /// Erbium, atomic number 68: a lanthanide.
    Er(68, "erbium", 3, 6, ElementCategory.LANTHANIDE, 167.26, 9.066, 1529, 2868, 1.24, new int[] {3}),
    /// Thulium, atomic number 69: a lanthanide.
    Tm(69, "thulium", 3, 6, ElementCategory.LANTHANIDE, 168.93, 9.32, 1545, 1950, 1.25, new int[] {3}),
    /// Ytterbium, atomic number 70: a lanthanide.
    Yb(70, "ytterbium", 3, 6, ElementCategory.LANTHANIDE, 173.05, 6.9, 824, 1196, 1.1, new int[] {3, 2}),
    /// Lutetium, atomic number 71: a lanthanide.
    Lu(71, "lutetium", 3, 6, ElementCategory.LANTHANIDE, 174.97, 9.841, 1652, 3402, 1.27, new int[] {3}),
    /// Hafnium, atomic number 72: a transition metal.
    Hf(72, "hafnium", 4, 6, ElementCategory.TRANSITION_METAL, 178.49, 13.31, 2233, 4603, 1.3, new int[] {4}),
    /// Tantalum, atomic number 73: a transition metal.
    Ta(73, "tantalum", 5, 6, ElementCategory.TRANSITION_METAL, 180.95, 16.69, 3017, 5458, 1.5, new int[] {5}),
    /// Tungsten, atomic number 74: a transition metal.
    W(74, "tungsten", 6, 6, ElementCategory.TRANSITION_METAL, 183.84, 19.25, 3422, 5555, 2.36, new int[] {6, 4}),
    /// Rhenium, atomic number 75: a transition metal.
    Re(75, "rhenium", 7, 6, ElementCategory.TRANSITION_METAL, 186.21, 21.02, 3186, 5596, 1.9, new int[] {4, 7}),
    /// Osmium, atomic number 76: a transition metal.
    Os(76, "osmium", 8, 6, ElementCategory.TRANSITION_METAL, 190.23, 22.59, 3033, 5012, 2.2, new int[] {4, 8}),
    /// Iridium, atomic number 77: a transition metal.
    Ir(77, "iridium", 9, 6, ElementCategory.TRANSITION_METAL, 192.22, 22.56, 2446, 4428, 2.2, new int[] {4, 3}),
    /// Platinum, atomic number 78: a transition metal.
    Pt(78, "platinum", 10, 6, ElementCategory.TRANSITION_METAL, 195.08, 21.45, 1768.3, 3825, 2.28, new int[] {4, 2}),
    /// Gold, atomic number 79: a transition metal.
    Au(79, "gold", 11, 6, ElementCategory.TRANSITION_METAL, 196.97, 19.3, 1064.18, 2856, 2.54, new int[] {3, 1}),
    /// Mercury, atomic number 80: a transition metal.
    Hg(80, "mercury", 12, 6, ElementCategory.TRANSITION_METAL, 200.59, 13.534, -38.829, 356.73, 2.0, new int[] {2, 1}),
    /// Thallium, atomic number 81: a post-transition metal.
    Tl(81, "thallium", 13, 6, ElementCategory.POST_TRANSITION_METAL, 204.38, 11.85, 304, 1473, 1.62, new int[] {1, 3}),
    /// Lead, atomic number 82: a post-transition metal.
    Pb(82, "lead", 14, 6, ElementCategory.POST_TRANSITION_METAL, 207.2, 11.34, 327.46, 1749, 2.33, new int[] {2, 4}),
    /// Bismuth, atomic number 83: a post-transition metal.
    Bi(83, "bismuth", 15, 6, ElementCategory.POST_TRANSITION_METAL, 208.98, 9.78, 271.5, 1564, 2.02, new int[] {3, 5}),
    /// Polonium, atomic number 84: a post-transition metal.
    Po(84, "polonium", 16, 6, ElementCategory.POST_TRANSITION_METAL, 209, 9.196, 254, 962, 2.0, new int[] {4, 2}),
    /// Astatine, atomic number 85: a halogen.
    At(85, "astatine", 17, 6, ElementCategory.HALOGEN, 210, NaN, 302, 337, 2.2, new int[] {-1, 1}),
    /// Radon, atomic number 86: a noble gas.
    Rn(86, "radon", 18, 6, ElementCategory.NOBLE_GAS, 222, 0.00973, -71, -61.7, 2.2, new int[] {2}),
    /// Francium, atomic number 87: an alkali metal.
    Fr(87, "francium", 1, 7, ElementCategory.ALKALI_METAL, 223, NaN, 27, 677, 0.7, new int[] {1}),
    /// Radium, atomic number 88: an alkaline earth metal.
    Ra(88, "radium", 2, 7, ElementCategory.ALKALINE_EARTH_METAL, 226, 5.5, 700, 1737, 0.9, new int[] {2}),
    /// Actinium, atomic number 89: an actinide.
    Ac(89, "actinium", 3, 7, ElementCategory.ACTINIDE, 227, 10.07, 1050, 3200, 1.1, new int[] {3}),
    /// Thorium, atomic number 90: an actinide.
    Th(90, "thorium", 3, 7, ElementCategory.ACTINIDE, 232.04, 11.72, 1750, 4788, 1.3, new int[] {4}),
    /// Protactinium, atomic number 91: an actinide.
    Pa(91, "protactinium", 3, 7, ElementCategory.ACTINIDE, 231.04, 15.37, 1568, 4027, 1.5, new int[] {5, 4}),
    /// Uranium, atomic number 92: an actinide.
    U(92, "uranium", 3, 7, ElementCategory.ACTINIDE, 238.03, 19.1, 1135, 4131, 1.38, new int[] {6, 4}),
    /// Neptunium, atomic number 93: an actinide.
    Np(93, "neptunium", 3, 7, ElementCategory.ACTINIDE, 237, 20.45, 644, 3902, 1.36, new int[] {5, 4}),
    /// Plutonium, atomic number 94: an actinide.
    Pu(94, "plutonium", 3, 7, ElementCategory.ACTINIDE, 244, 19.84, 639.4, 3228, 1.28, new int[] {4, 6}),
    /// Americium, atomic number 95: an actinide.
    Am(95, "americium", 3, 7, ElementCategory.ACTINIDE, 243, 13.69, 1176, 2607, 1.13, new int[] {3}),
    /// Curium, atomic number 96: an actinide.
    Cm(96, "curium", 3, 7, ElementCategory.ACTINIDE, 247, 13.51, 1340, 3110, 1.28, new int[] {3}),
    /// Berkelium, atomic number 97: an actinide.
    Bk(97, "berkelium", 3, 7, ElementCategory.ACTINIDE, 247, 14.79, 986, 2627, 1.3, new int[] {3, 4}),
    /// Californium, atomic number 98: an actinide.
    Cf(98, "californium", 3, 7, ElementCategory.ACTINIDE, 251, 15.1, 900, 1470, 1.3, new int[] {3}),
    /// Einsteinium, atomic number 99: an actinide.
    Es(99, "einsteinium", 3, 7, ElementCategory.ACTINIDE, 252, 8.84, 860, NaN, 1.3, new int[] {3}),
    /// Fermium, atomic number 100: an actinide.
    Fm(100, "fermium", 3, 7, ElementCategory.ACTINIDE, 257, NaN, 1527, NaN, 1.3, new int[] {3}),
    /// Mendelevium, atomic number 101: an actinide.
    Md(101, "mendelevium", 3, 7, ElementCategory.ACTINIDE, 258, NaN, 827, NaN, 1.3, new int[] {3, 2}),
    /// Nobelium, atomic number 102: an actinide.
    No(102, "nobelium", 3, 7, ElementCategory.ACTINIDE, 259, NaN, 827, NaN, 1.3, new int[] {2, 3}),
    /// Lawrencium, atomic number 103: an actinide.
    Lr(103, "lawrencium", 3, 7, ElementCategory.ACTINIDE, 266, NaN, 1627, NaN, 1.3, new int[] {3}),
    /// Rutherfordium, atomic number 104: a transition metal.
    Rf(104, "rutherfordium", 4, 7, ElementCategory.TRANSITION_METAL, 267, NaN, NaN, NaN, NaN, new int[] {4}),
    /// Dubnium, atomic number 105: a transition metal.
    Db(105, "dubnium", 5, 7, ElementCategory.TRANSITION_METAL, 268, NaN, NaN, NaN, NaN, new int[] {5}),
    /// Seaborgium, atomic number 106: a transition metal.
    Sg(106, "seaborgium", 6, 7, ElementCategory.TRANSITION_METAL, 269, NaN, NaN, NaN, NaN, new int[] {6}),
    /// Bohrium, atomic number 107: a transition metal.
    Bh(107, "bohrium", 7, 7, ElementCategory.TRANSITION_METAL, 270, NaN, NaN, NaN, NaN, new int[] {7}),
    /// Hassium, atomic number 108: a transition metal.
    Hs(108, "hassium", 8, 7, ElementCategory.TRANSITION_METAL, 269, NaN, NaN, NaN, NaN, new int[] {8}),
    /// Meitnerium, atomic number 109. Its family is not known yet.
    Mt(109, "meitnerium", 9, 7, ElementCategory.UNKNOWN, 278, NaN, NaN, NaN, NaN, new int[0]),
    /// Darmstadtium, atomic number 110. Its family is not known yet.
    Ds(110, "darmstadtium", 10, 7, ElementCategory.UNKNOWN, 281, NaN, NaN, NaN, NaN, new int[0]),
    /// Roentgenium, atomic number 111. Its family is not known yet.
    Rg(111, "roentgenium", 11, 7, ElementCategory.UNKNOWN, 282, NaN, NaN, NaN, NaN, new int[0]),
    /// Copernicium, atomic number 112: a transition metal.
    Cn(112, "copernicium", 12, 7, ElementCategory.TRANSITION_METAL, 285, NaN, NaN, NaN, NaN, new int[] {2}),
    /// Nihonium, atomic number 113. Its family is not known yet.
    Nh(113, "nihonium", 13, 7, ElementCategory.UNKNOWN, 286, NaN, NaN, NaN, NaN, new int[0]),
    /// Flerovium, atomic number 114. Its family is not known yet.
    Fl(114, "flerovium", 14, 7, ElementCategory.UNKNOWN, 289, NaN, NaN, NaN, NaN, new int[0]),
    /// Moscovium, atomic number 115. Its family is not known yet.
    Mc(115, "moscovium", 15, 7, ElementCategory.UNKNOWN, 290, NaN, NaN, NaN, NaN, new int[0]),
    /// Livermorium, atomic number 116. Its family is not known yet.
    Lv(116, "livermorium", 16, 7, ElementCategory.UNKNOWN, 293, NaN, NaN, NaN, NaN, new int[0]),
    /// Tennessine, atomic number 117. Its family is not known yet.
    Ts(117, "tennessine", 17, 7, ElementCategory.UNKNOWN, 294, NaN, NaN, NaN, NaN, new int[0]),
    /// Oganesson, atomic number 118. Its family is not known yet.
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

    /// The number of protons in the nucleus: 1 for hydrogen, 6 for carbon, 26 for iron.
    public int atomicNumber() {
        return atomicNumber;
    }

    /// The short name on the periodic table, such as Fe.
    public String symbol() {
        return name();
    }

    /// The English name, such as iron.
    public String elementName() {
        return elementName;
    }

    /// The column of the periodic table, from 1 to 18. Lanthanides and actinides are stored as group 3.
    public int group() {
        return group;
    }

    /// The row of the periodic table, from 1 to 7.
    public int period() {
        return period;
    }

    /// The family in the periodic table, such as the noble gases.
    public ElementCategory category() {
        return category;
    }

    /// How heavy one mole of atoms is.
    public MolarMass molarMass() {
        return MolarMass.ofGramsPerMole(atomicWeight);
    }

    /// The conventional atomic weight, in grams per mole.
    public double atomicWeight() {
        return atomicWeight;
    }

    /// How heavy one cubic meter is. Gases are at 0 degrees Celsius and 1 atmosphere.
    public Density density() {
        return new Density(known(density, "density") * 1000, Density.Unit.kg_m3);
    }

    /// True if the density is known.
    public boolean hasDensity() {
        return !Double.isNaN(density);
    }

    /// The temperature where the solid melts, at 1 atmosphere.
    public Temperature meltingPoint() {
        return new Temperature(known(meltingPoint, "melting point"), Temperature.Unit.degC);
    }

    /// True if the melting point is known.
    public boolean hasMeltingPoint() {
        return !Double.isNaN(meltingPoint);
    }

    /// How far the melting point is above absolute zero. A chart can plot this, because 0 kelvin really is zero.
    /// A chart cannot plot a [Temperature] itself: 20 degrees Celsius is not twice as warm as 10.
    public TemperatureDifference meltingPointAboveAbsoluteZero() {
        return AbsoluteZero.distanceTo(meltingPoint());
    }

    /// The temperature where the liquid boils, at 1 atmosphere.
    public Temperature boilingPoint() {
        return new Temperature(known(boilingPoint, "boiling point"), Temperature.Unit.degC);
    }

    /// True if the boiling point is known.
    public boolean hasBoilingPoint() {
        return !Double.isNaN(boilingPoint);
    }

    /// How far the boiling point is above absolute zero, so that a chart can plot it.
    public TemperatureDifference boilingPointAboveAbsoluteZero() {
        return AbsoluteZero.distanceTo(boilingPoint());
    }

    /// Pauling electronegativity. Noble gases of period 1 to 3 have none in our table.
    public double electronegativity() {
        return known(electronegativity, "electronegativity");
    }

    /// True if the electronegativity is known.
    public boolean hasElectronegativity() {
        return !Double.isNaN(electronegativity);
    }

    /// The oxidation states that this element often has, such as +2 and +3 for iron.
    public int[] oxidationStates() {
        return Arrays.copyOf(oxidationStates, oxidationStates.length);
    }

    /// True for the metals, such as iron and sodium. Metalloids such as silicon are not metals.
    public boolean isMetal() {
        return category.isMetal();
    }

    /// True if the element is liquid at this temperature, at 1 atmosphere.
    public boolean isLiquidAt(Temperature temperature) {
        if (!hasMeltingPoint() || !hasBoilingPoint()) {
            return false;
        }
        double kelvin = AbsoluteZero.distanceTo(temperature).si();
        double melting = AbsoluteZero.distanceTo(meltingPoint()).si();
        double boiling = AbsoluteZero.distanceTo(boilingPoint()).si();
        return melting <= kelvin && kelvin < boiling;
    }

    /// The element with this atomic number: 6 gives carbon.
    /// @throws IllegalArgumentException if the number is not from 1 to 118
    public static Element byAtomicNumber(int atomicNumber) {
        if (atomicNumber < 1 || atomicNumber > 118) {
            throw new IllegalArgumentException("There is no element with atomic number " + atomicNumber);
        }
        return values()[atomicNumber - 1];
    }

    /// The element with this symbol, such as `Fe` for iron. Capitals do not matter: `fe` and `FE` work too.
    /// @throws IllegalArgumentException if there is no element with this symbol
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
