package jquanta.chemistry.elements;

/// The families of the periodic table, such as alkali metals and noble gases. Students use them to see why elements in one
/// column behave alike.
public enum ElementCategory {

    /// Group 1 without hydrogen, such as sodium. Soft metals that react strongly with water.
    ALKALI_METAL("alkali metal"),
    /// Group 2, such as calcium and magnesium.
    ALKALINE_EARTH_METAL("alkaline earth metal"),
    /// The middle of the table, groups 3 to 12, such as iron and copper.
    TRANSITION_METAL("transition metal"),
    /// The softer metals to the right of the transition metals, such as aluminum and tin.
    POST_TRANSITION_METAL("post-transition metal"),
    /// Between metals and nonmetals, such as silicon.
    METALLOID("metalloid"),
    /// Nonmetals that are not halogens or noble gases, such as carbon and oxygen.
    NONMETAL("nonmetal"),
    /// Group 17, such as chlorine. They take one electron easily.
    HALOGEN("halogen"),
    /// Group 18, such as helium and neon. They hardly react.
    NOBLE_GAS("noble gas"),
    /// The first row below the table, from lanthanum to lutetium.
    LANTHANIDE("lanthanide"),
    /// The second row below the table, from actinium to lawrencium. All are radioactive.
    ACTINIDE("actinide"),
    /// The newest heavy elements, of which too little is known.
    UNKNOWN("unknown");

    private final String label;

    ElementCategory(String label) {
        this.label = label;
    }

    /// True for the families of metals. Metalloids are not metals.
    public boolean isMetal() {
        return this == ALKALI_METAL
                || this == ALKALINE_EARTH_METAL
                || this == TRANSITION_METAL
                || this == POST_TRANSITION_METAL
                || this == LANTHANIDE
                || this == ACTINIDE;
    }

    @Override
    public String toString() {
        return label;
    }
}
