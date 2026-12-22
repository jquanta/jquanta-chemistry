package jquanta.chemistry.formula;

import jquanta.chemistry.elements.Element;
import jquanta.chemistry.quantities.MolarMass;
import org.djunits.quantity.AmountOfSubstance;
import org.djunits.quantity.Mass;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;

/// What a substance is made of: how many atoms of each element, and whether it is an ion.
///
/// You can write a formula as a string, as chemists do:
///
/// ```
/// Formula water = Formula.of("H2O");
/// Formula lime = Formula.of("Ca(OH)2");
/// Formula gypsum = Formula.of("CaSO4·2H2O");
/// ```
///
/// Or you can build it from elements, so that a typing mistake does not compile:
///
/// ```
/// Formula water = Formula.of(Element.H, 2, Element.O, 1);
/// ```
public final class Formula {

    private final Map<Element, Integer> atoms;
    private final int charge;
    private final String text;

    private Formula(Map<Element, Integer> atoms, int charge, String text) {
        if (atoms.isEmpty()) {
            throw new IllegalArgumentException("A formula needs at least one atom");
        }
        EnumMap<Element, Integer> copy = new EnumMap<>(Element.class);
        for (Map.Entry<Element, Integer> entry : atoms.entrySet()) {
            if (entry.getValue() == null || entry.getValue() <= 0) {
                throw new IllegalArgumentException("Every element in a formula needs a positive atom count");
            }
            copy.put(entry.getKey(), entry.getValue());
        }
        this.atoms = Collections.unmodifiableMap(copy);
        this.charge = charge;
        this.text = text;
    }

    /// Reads a formula such as `H2O`, `Ca(OH)2`, `K4[Fe(CN)6]` or `CuSO4·5H2O`, or an ion such as `Fe3+`, `NH4+`,
    /// `SO42-`, `SO4^2-` or `[Cu(H2O)6]2+`.
    public static Formula of(String formula) {
        return Parser.parse(formula);
    }

    /// Builds a formula from pairs of element and count: `Formula.of(Element.H, 2, Element.O, 1)`.
    /// The compiler already knows the elements, so a misspelled symbol cannot slip through.
    public static Formula of(Object... elementCountPairs) {
        if (elementCountPairs == null || elementCountPairs.length == 0 || elementCountPairs.length % 2 != 0) {
            throw new IllegalArgumentException("Give pairs of element and count, such as H, 2, O, 1");
        }
        EnumMap<Element, Integer> atoms = new EnumMap<>(Element.class);
        StringBuilder text = new StringBuilder();
        for (int i = 0; i < elementCountPairs.length; i += 2) {
            if (!(elementCountPairs[i] instanceof Element element)) {
                throw new IllegalArgumentException("Expected an Element at position " + i);
            }
            int count = countOf(elementCountPairs[i + 1], i + 1);
            atoms.merge(element, count, Integer::sum);
            text.append(element.symbol());
            if (count != 1) {
                text.append(count);
            }
        }
        return new Formula(atoms, 0, text.toString());
    }

    /// Gives a formula a charge: `Formula.ion("SO4", -2)` is sulfate. Its text puts a `^` before the charge
    /// when the formula ends with a digit, as in `SO4^2-`, so that you can still see where the count stops. `NH4+` and `NO3-`
    /// need no `^`.
    public static Formula ion(String formula, int charge) {
        Formula parsed = of(formula);
        Formula plain = new Formula(parsed.atoms, charge, parsed.text + chargeText(charge));
        if (charge == 0 || !Character.isDigit(parsed.text.charAt(parsed.text.length() - 1))) {
            return plain;
        }
        if (Math.abs(charge) == 1 && of(plain.text).equals(plain)) {
            return plain;
        }
        return new Formula(parsed.atoms, charge, parsed.text + "^" + chargeText(charge));
    }

    /// How many atoms of each element: H₂O gives H = 2 and O = 1.
    public Map<Element, Integer> atoms() {
        return atoms;
    }

    /// How many atoms of this element, or 0 if it is not in the formula.
    public int atomCount(Element element) {
        return atoms.getOrDefault(element, 0);
    }

    /// How many atoms in total: 3 for H₂O.
    public int totalAtoms() {
        return atoms.values().stream().mapToInt(Integer::intValue).sum();
    }

    /// The charge: 0 for a molecule, −2 for sulfate, +1 for ammonium.
    public int charge() {
        return charge;
    }

    /// True if the charge is not zero.
    public boolean isIon() {
        return charge != 0;
    }

    /// How heavy one mole is, from the atomic weights of the elements.
    public MolarMass molarMass() {
        double grams = 0;
        for (Map.Entry<Element, Integer> entry : atoms.entrySet()) {
            grams += entry.getKey().atomicWeight() * entry.getValue();
        }
        return MolarMass.ofGramsPerMole(grams);
    }

    /// Which part of the mass is this element: 0.888 for oxygen in water.
    public double massFraction(Element element) {
        int count = atomCount(element);
        if (count == 0) {
            return 0;
        }
        return (element.atomicWeight() * count) / molarMass().gramsPerMole();
    }

    /// How heavy this element is in one mole of the substance.
    public Mass massOf(Element element) {
        return molarMass().multiply(new AmountOfSubstance(massFraction(element), AmountOfSubstance.Unit.mol));
    }

    /// The formula as text, such as `H2O` or `SO4^2-`.
    public String text() {
        return text;
    }

    private static int countOf(Object value, int position) {
        if (value instanceof Integer count) {
            if (count <= 0) {
                throw new IllegalArgumentException("The count at position " + position + " must be more than zero");
            }
            return count;
        }
        throw new IllegalArgumentException("Expected a count at position " + position);
    }

    private static String chargeText(int charge) {
        if (charge == 0) {
            return "";
        }
        int size = Math.abs(charge);
        String sign = charge > 0 ? "+" : "-";
        return size == 1 ? sign : size + sign;
    }

    @Override
    public boolean equals(Object object) {
        return object instanceof Formula other && charge == other.charge && atoms.equals(other.atoms);
    }

    @Override
    public int hashCode() {
        return Objects.hash(atoms, charge);
    }

    @Override
    public String toString() {
        return text;
    }

    /// Recursive descent parser for school formulas, including nested groups and hydrates.
    private static final class Parser {

        private final String source;
        private int index;

        private Parser(String source) {
            this.source = source;
        }

        static Formula parse(String formula) {
            if (formula == null || formula.isBlank()) {
                throw new IllegalArgumentException("A formula cannot be empty");
            }
            String cleaned = formula.trim().replace(" ", "");
            Parser parser = new Parser(cleaned);
            Map<Element, Integer> atoms = parser.parseHydrate();
            int charge = parser.parseCharge();
            if (parser.index != cleaned.length()) {
                throw new IllegalArgumentException("Cannot read the formula " + formula + " at: " + cleaned.substring(parser.index));
            }
            return new Formula(atoms, charge, formula.trim());
        }

        private Map<Element, Integer> parseHydrate() {
            Map<Element, Integer> atoms = parseGroupBody(false);
            if (index < source.length() && isHydrateMark(source.charAt(index))) {
                index++;
                int waters = 1;
                if (index < source.length() && Character.isDigit(source.charAt(index))) {
                    waters = parseNumber();
                }
                Map<Element, Integer> water = parseGroupBody(false);
                add(atoms, water, waters);
            }
            return atoms;
        }

        private Map<Element, Integer> parseGroupBody(boolean nested) {
            Map<Element, Integer> atoms = new TreeMap<>();
            boolean any = false;
            while (index < source.length()) {
                char c = source.charAt(index);
                if (isCloser(c)) {
                    if (!nested) {
                        throw new IllegalArgumentException("Unexpected " + c + " in formula " + source);
                    }
                    break;
                }
                if (isHydrateMark(c) || c == '+' || c == '-' || c == '^' || startsCharge()) {
                    break;
                }
                if (isOpener(c)) {
                    index++;
                    Map<Element, Integer> inner = parseGroupBody(true);
                    char closer = closerOf(c);
                    if (index >= source.length() || source.charAt(index) != closer) {
                        throw new IllegalArgumentException("Missing " + closer + " in formula " + source);
                    }
                    index++;
                    int count = closer == ')' ? optionalAtomCount(false) : optionalBracketCount();
                    add(atoms, inner, count);
                    any = true;
                } else if (Character.isUpperCase(c)) {
                    boolean alone = !nested && !any;
                    Element element = parseElement();
                    int count = optionalAtomCount(alone);
                    atoms.merge(element, count, Integer::sum);
                    any = true;
                } else {
                    throw new IllegalArgumentException("Cannot read '" + c + "' in formula " + source);
                }
            }
            if (!any) {
                throw new IllegalArgumentException("Empty group in formula " + source);
            }
            return atoms;
        }

        private Element parseElement() {
            int start = index;
            index++;
            if (index < source.length() && Character.isLowerCase(source.charAt(index))) {
                index++;
            }
            return Element.bySymbol(source.substring(start, index));
        }

        /// True if the rest of the formula is a charge such as `3+` or `2-`.
        private boolean startsCharge() {
            int i = index;
            if (i >= source.length() || !Character.isDigit(source.charAt(i))) {
                return false;
            }
            while (i < source.length() && Character.isDigit(source.charAt(i))) {
                i++;
            }
            return i < source.length() && (source.charAt(i) == '+' || source.charAt(i) == '-');
        }

        /// Digits after an element or a group in round brackets are an atom count, unless they end the formula with a
        /// sign and hold the charge:
        /// - One element alone: the digits are the charge, as in `Fe3+` and `O2-`.
        /// - One digit after a group of elements: it is the count, and the charge is 1, as in `NH4+` and `NO3-`.
        /// - Two or more digits: the last one is the charge, as in `SO42-`, `PO43-` and `Hg22+`.
        ///
        /// A charge with `^`, as in `O2^-` or `SO4^2-`, is always clear.
        private int optionalAtomCount(boolean alone) {
            if (index >= source.length() || !Character.isDigit(source.charAt(index))) {
                return 1;
            }
            int start = index;
            int end = endOfDigits(start);
            if (end == source.length() || (source.charAt(end) != '+' && source.charAt(end) != '-')) {
                return parseNumber();
            }
            if (!signEndsFormula(end)) {
                // Something after the sign, as in Fe3+3: the digits cannot be a count, and the charge shows the mistake
                return 1;
            }
            if (source.charAt(end - 1) == '0') {
                return parseNumber();
            }
            if (end - start == 1) {
                if (alone) {
                    return 1;
                }
                return parseNumber();
            }
            String digits = source.substring(start, end - 1);
            index = end - 1;
            int count = Integer.parseInt(digits);
            if (count <= 0) {
                throw new IllegalArgumentException("A count in a formula must be more than zero");
            }
            return count;
        }

        /// Digits after square brackets that end the formula with a sign are the charge, as in `[Fe(CN)6]4-`.
        private int optionalBracketCount() {
            if (index >= source.length() || !Character.isDigit(source.charAt(index))
                    || signEndsFormula(endOfDigits(index))) {
                return 1;
            }
            return parseNumber();
        }

        private int endOfDigits(int start) {
            int end = start;
            while (end < source.length() && Character.isDigit(source.charAt(end))) {
                end++;
            }
            return end;
        }

        /// True if the character at this place is `+` or `-`, and it is the last one of the formula.
        private boolean signEndsFormula(int place) {
            return place == source.length() - 1 && (source.charAt(place) == '+' || source.charAt(place) == '-');
        }

        private int parseNumber() {
            int start = index;
            while (index < source.length() && Character.isDigit(source.charAt(index))) {
                index++;
            }
            int value = Integer.parseInt(source.substring(start, index));
            if (value <= 0) {
                throw new IllegalArgumentException("A count in a formula must be more than zero");
            }
            return value;
        }

        private int parseCharge() {
            if (index >= source.length()) {
                return 0;
            }
            char c = source.charAt(index);
            if (c == '^') {
                index++;
            }
            if (index >= source.length()) {
                return 0;
            }
            c = source.charAt(index);
            if (c != '+' && c != '-') {
                // maybe 2+ or 2-
                if (Character.isDigit(c)) {
                    int size = parseNumber();
                    if (index >= source.length()) {
                        throw new IllegalArgumentException("A charge needs + or - in formula " + source);
                    }
                    char sign = source.charAt(index++);
                    if (sign == '+') {
                        return size;
                    }
                    if (sign == '-') {
                        return -size;
                    }
                }
                return 0;
            }
            index++;
            int size = 1;
            if (index < source.length() && Character.isDigit(source.charAt(index))) {
                size = parseNumber();
            }
            return c == '+' ? size : -size;
        }

        private static boolean isOpener(char c) {
            return c == '(' || c == '[' || c == '{';
        }

        private static boolean isCloser(char c) {
            return c == ')' || c == ']' || c == '}';
        }

        private static char closerOf(char opener) {
            return switch (opener) {
                case '[' -> ']';
                case '{' -> '}';
                default -> ')';
            };
        }

        private static boolean isHydrateMark(char c) {
            return c == '·' || c == '.' || c == '*' || c == '•';
        }

        private static void add(Map<Element, Integer> target, Map<Element, Integer> extra, int times) {
            for (Map.Entry<Element, Integer> entry : extra.entrySet()) {
                target.merge(entry.getKey(), entry.getValue() * times, Integer::sum);
            }
        }
    }
}
