package vanthoff.chemistry.formula;

import org.djunits.quantity.AmountOfSubstance;
import org.djunits.quantity.Mass;
import vanthoff.chemistry.elements.Element;
import vanthoff.chemistry.quantities.MolarMass;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;

/**
 * What a substance is made of: how many atoms of each element, and whether it is an ion.
 *
 * You can write a formula as a string, as chemists do:
 *
 * <pre>
 * Formula water = Formula.of("H2O");
 * Formula lime = Formula.of("Ca(OH)2");
 * Formula gypsum = Formula.of("CaSO4·2H2O");
 * </pre>
 *
 * Or you can build it from elements, so that a typing mistake does not compile:
 *
 * <pre>
 * Formula water = Formula.of(Element.H, 2, Element.O, 1);
 * </pre>
 */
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

    /** Reads a formula such as H2O, Ca(OH)2, K4[Fe(CN)6] or CuSO4·5H2O. */
    public static Formula of(String formula) {
        return Parser.parse(formula);
    }

    /**
     * Builds a formula from pairs of element and count: {@code Formula.of(Element.H, 2, Element.O, 1)}.
     * The compiler already knows the elements, so a misspelled symbol cannot slip through.
     */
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

    public static Formula ion(String formula, int charge) {
        Formula parsed = of(formula);
        return new Formula(parsed.atoms, charge, parsed.text + chargeText(charge));
    }

    public Map<Element, Integer> atoms() {
        return atoms;
    }

    public int atomCount(Element element) {
        return atoms.getOrDefault(element, 0);
    }

    public int totalAtoms() {
        return atoms.values().stream().mapToInt(Integer::intValue).sum();
    }

    public int charge() {
        return charge;
    }

    public boolean isIon() {
        return charge != 0;
    }

    /** How heavy one mole is, from the atomic weights of the elements. */
    public MolarMass molarMass() {
        double grams = 0;
        for (Map.Entry<Element, Integer> entry : atoms.entrySet()) {
            grams += entry.getKey().atomicWeight() * entry.getValue();
        }
        return MolarMass.ofGramsPerMole(grams);
    }

    /** Which part of the mass is this element: 0.888 for oxygen in water. */
    public double massFraction(Element element) {
        int count = atomCount(element);
        if (count == 0) {
            return 0;
        }
        return (element.atomicWeight() * count) / molarMass().gramsPerMole();
    }

    /** How heavy this element is in one mole of the substance. */
    public Mass massOf(Element element) {
        return molarMass().multiply(new AmountOfSubstance(massFraction(element), AmountOfSubstance.Unit.mol));
    }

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

    /** Recursive descent parser for school formulas, including nested groups and hydrates. */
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
            String cleaned = formula.trim()
                    .replace(" ", "")
                    .replace("[", "(")
                    .replace("]", ")")
                    .replace("{", "(")
                    .replace("}", ")");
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
                if (c == ')') {
                    if (!nested) {
                        throw new IllegalArgumentException("Unexpected ) in formula " + source);
                    }
                    break;
                }
                if (isHydrateMark(c) || c == '+' || c == '-' || c == '^' || startsCharge()) {
                    break;
                }
                if (c == '(') {
                    index++;
                    Map<Element, Integer> inner = parseGroupBody(true);
                    if (index >= source.length() || source.charAt(index) != ')') {
                        throw new IllegalArgumentException("Missing ) in formula " + source);
                    }
                    index++;
                    int count = optionalNumber();
                    add(atoms, inner, count);
                    any = true;
                } else if (Character.isUpperCase(c)) {
                    Element element = parseElement();
                    int count = optionalAtomCount();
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

        /** True if the rest of the formula is a charge such as 3+ or 2-. */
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

        private int optionalNumber() {
            if (index < source.length() && Character.isDigit(source.charAt(index))) {
                return parseNumber();
            }
            return 1;
        }

        /**
         * Digits after an element are an atom count, unless they are the charge, as in Fe3+. A count is never followed
         * immediately by + or -.
         */
        private int optionalAtomCount() {
            if (index >= source.length() || !Character.isDigit(source.charAt(index))) {
                return 1;
            }
            int start = index;
            int value = parseNumber();
            if (index < source.length()) {
                char next = source.charAt(index);
                if (next == '+' || next == '-') {
                    index = start;
                    return 1;
                }
            }
            return value;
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
