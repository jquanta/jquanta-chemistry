package jquanta.chemistry.exercises.level2;

import jquanta.chemistry.quantities.Concentration;
import jquanta.chemistry.quantities.Ph;
import jquanta.chemistry.solutions.Solutions;
import jquanta.common.charts.SimpleChart;
import org.djunits.quantity.Dimensionless;
import org.djunits.quantity.Volume;
import org.djunits.unit.Unitless;

/**
 * Solution of the exercise in exercises/docs/level-2/2_drop_by_drop.
 */
public class DropByDrop {

    public static final Concentration ACID = Concentration.ofMolesPerLiter(0.10);
    public static final Concentration BASE = Concentration.ofMolesPerLiter(0.10);
    public static final Volume ACID_VOLUME = new Volume(0.025, Volume.Unit.L);

    public static void main(String[] args) {
        SimpleChart chart = new SimpleChart("Drop by drop");
        chart.setXAxis("Base added", Volume.Unit.L);
        chart.setYAxis("pH");
        for (int millilitre = 0; millilitre <= 50; millilitre++) {
            Volume added = new Volume(millilitre / 1000.0, Volume.Unit.L);
            Ph ph = phAfter(added);
            chart.addPoint("Titration", added, ph.asDimensionless());
        }
        System.out.println("Start: " + phAfter(Volume.ZERO));
        System.out.println("At 25 mL: " + phAfter(new Volume(0.025, Volume.Unit.L)));
        System.out.println("At 26 mL: " + phAfter(new Volume(0.026, Volume.Unit.L)));
        chart.show();
    }

    public static Ph phAfter(Volume baseAdded) {
        if (baseAdded.si() == 0) {
            return Solutions.phOfStrongAcid(ACID);
        }
        return Solutions.titrationPh(ACID, ACID_VOLUME, BASE, baseAdded);
    }

    public static Dimensionless millilitres(int value) {
        return new Dimensionless(value, Unitless.BASE);
    }
}
