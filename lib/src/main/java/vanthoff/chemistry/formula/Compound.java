package vanthoff.chemistry.formula;

import vanthoff.chemistry.quantities.MolarMass;

/**
 * A substance with a common name and a formula, such as table salt and NaCl. The formula does the calculating, and the name
 * is for people.
 */
public record Compound(String name, Formula formula) {

    public Compound {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("A compound needs a name");
        }
        if (formula == null) {
            throw new IllegalArgumentException("A compound needs a formula");
        }
    }

    public static Compound of(String name, String formula) {
        return new Compound(name, Formula.of(formula));
    }

    public MolarMass molarMass() {
        return formula.molarMass();
    }

    public static final Compound WATER = of("water", "H2O");
    public static final Compound TABLE_SALT = of("table salt", "NaCl");
    public static final Compound SUGAR = of("sugar", "C12H22O11");
    public static final Compound BAKING_SODA = of("baking soda", "NaHCO3");
    public static final Compound CHALK = of("chalk", "CaCO3");
    public static final Compound VINEGAR_ACID = of("acetic acid", "CH3COOH");
    public static final Compound CARBON_DIOXIDE = of("carbon dioxide", "CO2");
    public static final Compound OXYGEN = of("oxygen", "O2");
    public static final Compound HYDROGEN = of("hydrogen", "H2");
    public static final Compound OCTANE = of("octane", "C8H18");
    public static final Compound AMMONIA = of("ammonia", "NH3");
    public static final Compound METHANE = of("methane", "CH4");
    public static final Compound RUST = of("rust", "Fe2O3");
    public static final Compound QUICKLIME = of("quicklime", "CaO");
    public static final Compound SLAKED_LIME = of("slaked lime", "Ca(OH)2");

    @Override
    public String toString() {
        return name + " (" + formula + ")";
    }
}
