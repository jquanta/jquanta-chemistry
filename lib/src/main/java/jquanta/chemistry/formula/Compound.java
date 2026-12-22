package jquanta.chemistry.formula;

import jquanta.chemistry.quantities.MolarMass;

/// A substance with a common name and a formula, such as table salt and NaCl. The formula does the calculating, and the name
/// is for people.
public record Compound(String name, Formula formula) {

    /// Checks the name and the formula.
    /// @throws IllegalArgumentException if the name is empty or the formula is missing
    public Compound {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("A compound needs a name");
        }
        if (formula == null) {
            throw new IllegalArgumentException("A compound needs a formula");
        }
    }

    /// A compound from a name and a formula string: `Compound.of("water", "H2O")`.
    public static Compound of(String name, String formula) {
        return new Compound(name, Formula.of(formula));
    }

    /// How heavy one mole is, from the formula.
    public MolarMass molarMass() {
        return formula.molarMass();
    }

    /// Water, H₂O.
    public static final Compound WATER = of("water", "H2O");
    /// Table salt, NaCl.
    public static final Compound TABLE_SALT = of("table salt", "NaCl");
    /// Sugar from the kitchen (sucrose), C₁₂H₂₂O₁₁.
    public static final Compound SUGAR = of("sugar", "C12H22O11");
    /// Baking soda, NaHCO₃.
    public static final Compound BAKING_SODA = of("baking soda", "NaHCO3");
    /// Chalk and limestone, CaCO₃.
    public static final Compound CHALK = of("chalk", "CaCO3");
    /// Acetic acid, the acid in vinegar, CH₃COOH.
    public static final Compound VINEGAR_ACID = of("acetic acid", "CH3COOH");
    /// Carbon dioxide, CO₂.
    public static final Compound CARBON_DIOXIDE = of("carbon dioxide", "CO2");
    /// Oxygen gas, O₂.
    public static final Compound OXYGEN = of("oxygen", "O2");
    /// Hydrogen gas, H₂.
    public static final Compound HYDROGEN = of("hydrogen", "H2");
    /// Octane, a big part of gasoline, C₈H₁₈.
    public static final Compound OCTANE = of("octane", "C8H18");
    /// Ammonia, NH₃.
    public static final Compound AMMONIA = of("ammonia", "NH3");
    /// Methane, natural gas, CH₄.
    public static final Compound METHANE = of("methane", "CH4");
    /// Rust, Fe₂O₃.
    public static final Compound RUST = of("rust", "Fe2O3");
    /// Quicklime, CaO. It gets hot with water.
    public static final Compound QUICKLIME = of("quicklime", "CaO");
    /// Slaked lime, Ca(OH)₂: quicklime after it took up water.
    public static final Compound SLAKED_LIME = of("slaked lime", "Ca(OH)2");

    @Override
    public String toString() {
        return name + " (" + formula + ")";
    }
}
