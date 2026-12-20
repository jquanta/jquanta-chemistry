package vanthoff.exercises.examples;

import org.djunits.quantity.def.Quantity;
import org.djunits.unit.UnitInterface;

import java.math.BigDecimal;
import java.math.MathContext;

/**
 * Shows a quantity with three digits, such as 18.0 g. More digits only look precise.
 */
final class Rounded {

    private static final MathContext THREE_DIGITS = new MathContext(3);

    private Rounded() {
    }

    static <Q extends Quantity<Q>> String text(Quantity<Q> quantity, UnitInterface<Q> unit) {
        BigDecimal value = new BigDecimal(quantity.as(unit).getInUnit()).round(THREE_DIGITS).stripTrailingZeros();
        return value.toPlainString() + " " + unit.getDisplayAbbreviation();
    }
}
