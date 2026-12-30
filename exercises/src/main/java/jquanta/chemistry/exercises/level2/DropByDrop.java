package jquanta.chemistry.exercises.level2;

import jquanta.chemistry.quantities.Concentration;
import jquanta.chemistry.quantities.Ph;
import jquanta.chemistry.solutions.Solutions;
import jquanta.common.charts.SimpleChart;
import org.djunits.quantity.Volume;

/**
 * Solution of the exercise in exercises/docs/level-2/2_drop_by_drop.
 */
public class DropByDrop {

    static final Concentration ACID = Concentration.ofMolesPerLiter(0.10);
    static final Concentration BASE = Concentration.ofMolesPerLiter(0.10);
    static final Volume ACID_VOLUME = milliliters(25);

    public static void main(String[] args) {
        for (double added : new double[] {0, 10, 20, 24, 24.95, 25, 25.05, 26, 30, 50}) {
            System.out.printf("%5.2f mL: pH %.2f%n", added, phAfter(milliliters(added)).value());
        }
        for (int ph = 2; ph <= 4; ph++) {
            System.out.printf("pH %d after %.2f mL%n", ph, baseUntil(ph));
        }
        System.out.println("Unknown acid, 17.3 mL of base: " + acidFrom(milliliters(17.3)));
        phChart().show();
        acidChart().show();
    }

    /** Step 1: the pH after you have added this much base. */
    static Ph phAfter(Volume added) {
        return Solutions.titrationPh(ACID, ACID_VOLUME, BASE, added);
    }

    /** Step 3: how much base it takes to get to this pH, in milliliters. Looks after every hundredth of a milliliter. */
    static double baseUntil(double ph) {
        int hundredths = 0;
        while (phAfter(milliliters(hundredths / 100.0)).value() < ph) {
            hundredths++;
        }
        return hundredths / 100.0;
    }

    /** Step 5: how strong an unknown acid is, if 25 mL of it needs this much base. */
    static Concentration acidFrom(Volume baseUsed) {
        return Concentration.of(BASE.multiply(baseUsed), ACID_VOLUME);
    }

    /** Step 2: the pH against the base that you added. */
    static SimpleChart phChart() {
        SimpleChart chart = new SimpleChart("Drop by drop");
        chart.setXAxis("Base added (mL)");
        chart.setYAxis("pH");
        for (int tenths = 0; tenths <= 500; tenths++) {
            chart.addPoint("pH", tenths / 10.0, phAfter(milliliters(tenths / 10.0)).value());
        }
        return chart;
    }

    /** Step 4: the acid itself against the base that you added. */
    static SimpleChart acidChart() {
        SimpleChart chart = new SimpleChart("The same drops, without pH");
        chart.setXAxis("Base added (mL)");
        chart.setYAxis("Acid (mol/L)");
        for (int tenths = 0; tenths <= 500; tenths++) {
            chart.addPoint("Acid", tenths / 10.0,
                    phAfter(milliliters(tenths / 10.0)).hydrogenIonConcentration().molesPerLiter());
        }
        return chart;
    }

    static Volume milliliters(double number) {
        return new Volume(number / 1000, Volume.Unit.L);
    }
}
