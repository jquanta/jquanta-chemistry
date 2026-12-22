package jquanta.chemistry.reaction;

import jquanta.chemistry.elements.Element;
import jquanta.chemistry.formula.Formula;
import jquanta.chemistry.internal.EquationBalancer;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/// A chemical reaction: substances on the left become substances on the right. A balanced reaction keeps every atom, and
/// every charge.
///
/// ```
/// Reaction burning = Reaction.unbalanced("C8H18 + O2", "CO2 + H2O").balance();
/// ```
public final class Reaction {

    private final List<Term> reactants;
    private final List<Term> products;

    /// A reaction with these terms on the left and on the right.
    /// @throws IllegalArgumentException if a side is missing or empty
    public Reaction(List<Term> reactants, List<Term> products) {
        if (reactants == null || reactants.isEmpty() || products == null || products.isEmpty()) {
            throw new IllegalArgumentException("A reaction needs reactants and products");
        }
        this.reactants = List.copyOf(reactants);
        this.products = List.copyOf(products);
    }

    /// The same as the constructor.
    public static Reaction of(List<Term> reactants, List<Term> products) {
        return new Reaction(reactants, products);
    }

    /// Reads an equation such as `"2 H2 + O2 -> 2 H2O"` or `"H2 + O2 = H2O"`.
    public static Reaction parse(String equation) {
        String[] sides = splitSides(equation);
        return new Reaction(parseSide(sides[0]), parseSide(sides[1]));
    }

    /// Reads both sides with coefficient 1, so that [#balance()] can find the right numbers.
    public static Reaction unbalanced(String reactants, String products) {
        return new Reaction(parseSide(reactants), parseSide(products));
    }

    /// The substances on the left, the ones that react.
    public List<Term> reactants() {
        return reactants;
    }

    /// The substances on the right, the ones that the reaction makes.
    public List<Term> products() {
        return products;
    }

    /// True if both sides have the same atoms and the same charge.
    public boolean isBalanced() {
        return imbalance().isEmpty();
    }

    /// Which elements or charges do not match. Empty if the reaction is balanced.
    public List<String> imbalance() {
        List<String> problems = new ArrayList<>();
        EnumSet<Element> elements = EnumSet.noneOf(Element.class);
        for (Term term : allTerms()) {
            elements.addAll(term.formula().atoms().keySet());
        }
        for (Element element : elements) {
            int left = countAtoms(reactants, element);
            int right = countAtoms(products, element);
            if (left != right) {
                problems.add(element.symbol() + ": " + left + " on the left, " + right + " on the right");
            }
        }
        int leftCharge = chargeOf(reactants);
        int rightCharge = chargeOf(products);
        if (leftCharge != rightCharge) {
            problems.add("charge: " + leftCharge + " on the left, " + rightCharge + " on the right");
        }
        return problems;
    }

    /// Does nothing if the reaction is balanced.
    /// @throws IllegalStateException if it is not, with the [#imbalance()] in the message
    public void requireBalanced() {
        List<String> problems = imbalance();
        if (!problems.isEmpty()) {
            throw new IllegalStateException("This reaction is not balanced: " + String.join("; ", problems));
        }
    }

    /// Finds the smallest whole-number coefficients that conserve atoms and charge.
    public Reaction balance() {
        List<Term> species = allTerms();
        EnumSet<Element> elements = EnumSet.noneOf(Element.class);
        boolean charged = false;
        for (Term term : species) {
            elements.addAll(term.formula().atoms().keySet());
            charged |= term.formula().isIon();
        }
        int rows = elements.size() + (charged ? 1 : 0);
        int[][] matrix = new int[rows][species.size()];
        int row = 0;
        for (Element element : elements) {
            for (int c = 0; c < species.size(); c++) {
                int sign = c < reactants.size() ? 1 : -1;
                matrix[row][c] = sign * species.get(c).formula().atomCount(element);
            }
            row++;
        }
        if (charged) {
            for (int c = 0; c < species.size(); c++) {
                int sign = c < reactants.size() ? 1 : -1;
                matrix[row][c] = sign * species.get(c).formula().charge();
            }
        }
        int[] coefficients = EquationBalancer.balance(matrix);
        if (coefficients.length == 0) {
            throw new IllegalArgumentException("This reaction cannot be balanced: " + this);
        }
        List<Term> left = new ArrayList<>();
        List<Term> right = new ArrayList<>();
        for (int i = 0; i < reactants.size(); i++) {
            left.add(new Term(coefficients[i], reactants.get(i).formula()));
        }
        for (int i = 0; i < products.size(); i++) {
            right.add(new Term(coefficients[reactants.size() + i], products.get(i).formula()));
        }
        Reaction balanced = new Reaction(left, right);
        balanced.requireBalanced();
        return balanced;
    }

    /// The term of this reactant, with its coefficient.
    /// @throws IllegalArgumentException if the formula is not on the left
    public Term reactant(Formula formula) {
        return find(reactants, formula);
    }

    /// The term of this product, with its coefficient.
    /// @throws IllegalArgumentException if the formula is not on the right
    public Term product(Formula formula) {
        return find(products, formula);
    }

    private Term find(List<Term> terms, Formula formula) {
        for (Term term : terms) {
            if (term.formula().equals(formula)) {
                return term;
            }
        }
        throw new IllegalArgumentException("This reaction does not contain " + formula);
    }

    private List<Term> allTerms() {
        List<Term> all = new ArrayList<>(reactants);
        all.addAll(products);
        return all;
    }

    private static int countAtoms(List<Term> terms, Element element) {
        int total = 0;
        for (Term term : terms) {
            total += term.coefficient() * term.formula().atomCount(element);
        }
        return total;
    }

    private static int chargeOf(List<Term> terms) {
        int total = 0;
        for (Term term : terms) {
            total += term.coefficient() * term.formula().charge();
        }
        return total;
    }

    private static String[] splitSides(String equation) {
        if (equation == null || equation.isBlank()) {
            throw new IllegalArgumentException("An equation cannot be empty");
        }
        String[] sides = equation.split("->|→|=>|=");
        if (sides.length != 2) {
            throw new IllegalArgumentException("An equation needs one arrow, such as -> : " + equation);
        }
        return sides;
    }

    private static List<Term> parseSide(String side) {
        List<Term> terms = new ArrayList<>();
        for (String token : splitSubstances(side)) {
            int i = 0;
            while (i < token.length() && Character.isDigit(token.charAt(i))) {
                i++;
            }
            // A leading number is a coefficient, unless the whole token is just a charge, which cannot happen here
            int coefficient = 1;
            String formulaText = token;
            if (i > 0 && i < token.length() && !Character.isDigit(token.charAt(i))) {
                coefficient = Integer.parseInt(token.substring(0, i));
                formulaText = token.substring(i).trim();
            }
            if (coefficient <= 0) {
                throw new IllegalArgumentException("A coefficient must be more than zero");
            }
            terms.add(new Term(coefficient, Formula.of(formulaText)));
        }
        return terms;
    }

    /// Splits `"Zn + Cu^2+"` into substances. A plus that belongs to a charge, as in `Cu^2+` or `Fe3+`, is not a separator.
    static List<String> splitSubstances(String side) {
        List<String> tokens = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        String text = side.trim();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == '+' && isSeparator(text, i, current)) {
                String token = current.toString().trim();
                if (token.isEmpty()) {
                    throw new IllegalArgumentException("Empty substance in equation side: " + side);
                }
                tokens.add(token);
                current.setLength(0);
            } else {
                current.append(c);
            }
        }
        String last = current.toString().trim();
        if (last.isEmpty()) {
            throw new IllegalArgumentException("Empty substance in equation side: " + side);
        }
        tokens.add(last);
        return tokens;
    }

    private static boolean isSeparator(String text, int plusIndex, StringBuilder current) {
        String soFar = current.toString().trim();
        if (soFar.isEmpty()) {
            return false;
        }
        char previous = soFar.charAt(soFar.length() - 1);
        int next = plusIndex + 1;
        while (next < text.length() && Character.isWhitespace(text.charAt(next))) {
            next++;
        }
        boolean nextIsSubstance = next < text.length() && text.charAt(next) != '+';
        boolean looksLikeCharge = previous == '^'
                || (Character.isDigit(previous) && !nextIsSubstance)
                || (Character.isLetter(previous) && !nextIsSubstance);
        return !looksLikeCharge;
    }

    @Override
    public boolean equals(Object object) {
        return object instanceof Reaction other && reactants.equals(other.reactants) && products.equals(other.products);
    }

    @Override
    public int hashCode() {
        return Objects.hash(reactants, products);
    }

    @Override
    public String toString() {
        return format(reactants) + " -> " + format(products);
    }

    private static String format(List<Term> terms) {
        return terms.stream().map(Term::toString).collect(Collectors.joining(" + "));
    }

    /// One substance in a reaction, with its coefficient.
    public record Term(int coefficient, Formula formula) {

        /// Checks the coefficient and the formula.
        /// @throws IllegalArgumentException if the coefficient is not more than zero, or the formula is missing
        public Term {
            if (coefficient <= 0) {
                throw new IllegalArgumentException("A coefficient must be more than zero");
            }
            if (formula == null) {
                throw new IllegalArgumentException("A term needs a formula");
            }
        }

        /// A term from a coefficient and a formula string: `Term.of(2, "H2O")`.
        public static Term of(int coefficient, String formula) {
            return new Term(coefficient, Formula.of(formula));
        }

        /// A term with coefficient 1.
        public static Term of(String formula) {
            return of(1, formula);
        }

        @Override
        public String toString() {
            return (coefficient == 1 ? "" : coefficient + " ") + formula;
        }
    }
}
