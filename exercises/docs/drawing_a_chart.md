# Drawing a chart

A chart often shows you more than a list of numbers. With `SimpleChart` you can draw one in three steps:

1. **Create** the chart and give it a title.
2. **Add** points to it.
3. **Show** it.

## Try it

Make a new class `ChartExample` in `exercises/src/main/java/jquanta/chemistry/exercises`, copy this into it, and run it:

```java
package jquanta.chemistry.exercises;

import jquanta.chemistry.elements.Element;
import jquanta.common.charts.SimpleChart;
import org.djunits.quantity.Dimensionless;
import org.djunits.quantity.Temperature;
import org.djunits.unit.Unitless;

public class ChartExample {

    public static void main(String[] args) {
        SimpleChart chart = new SimpleChart("Melting points");
        chart.setXAxis("Atomic number");
        chart.setYAxis("Melting point", Temperature.Unit.K);

        for (int z = 1; z <= 20; z++) {
            Element element = Element.byAtomicNumber(z);
            if (element.hasMeltingPoint()) {
                chart.addPoint("Elements",
                        new Dimensionless(z, Unitless.BASE),
                        element.meltingPointAboveAbsoluteZero());
            }
        }

        chart.show();
    }
}
```

The program stops when you close the window.

A chart can't show a `Temperature`, because 0 is not really zero there. 20 degrees Celsius is not twice as warm as 10. `meltingPointAboveAbsoluteZero` gives a `TemperatureDifference`: how far the melting point is above absolute zero. Then 0 really is zero, and the chart can plot it. That is why the axis shows kelvin (K), and not degrees Celsius. Subtract 273 to get degrees Celsius: silicon, number 14, melts at 1687 K, and that is 1414 °C.

## A titration curve

In [Drop by drop](./level-2/2_drop_by_drop/drop_by_drop.md) you plot pH against the volume of base. pH has no unit, so you add it as a dimensionless number:

```java
chart.addPoint("Titration", volume, ph.asDimensionless());
```

## Adding points

```java
chart.addPoint("Name of the line", x, y);
```

Points with the same name become a line. A name with only one point is a dot. The chart finds the units by itself. You can choose nicer units with `setXAxis` and `setYAxis`. If both are plain numbers, you can add them just like that: `chart.addPoint("Name of the line", 1, 2.5)`.
