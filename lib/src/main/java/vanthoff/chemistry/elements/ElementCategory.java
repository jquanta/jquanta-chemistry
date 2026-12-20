package vanthoff.chemistry.elements;

/**
 * The families of the periodic table, such as alkali metals and noble gases. Students use them to see why elements in one
 * column behave alike.
 */
public enum ElementCategory {

    ALKALI_METAL("alkali metal"),
    ALKALINE_EARTH_METAL("alkaline earth metal"),
    TRANSITION_METAL("transition metal"),
    POST_TRANSITION_METAL("post-transition metal"),
    METALLOID("metalloid"),
    NONMETAL("nonmetal"),
    HALOGEN("halogen"),
    NOBLE_GAS("noble gas"),
    LANTHANIDE("lanthanide"),
    ACTINIDE("actinide"),
    UNKNOWN("unknown");

    private final String label;

    ElementCategory(String label) {
        this.label = label;
    }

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
