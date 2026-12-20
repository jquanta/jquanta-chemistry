# Drop by drop

**Add base to acid 1 mL at a time and plot pH. Why does pH barely move, and then suddenly cliff-jump?**

![A titration curve with a sharp jump around 25 mL](titration.svg)

In a titration you add base to acid, drop by drop, until the acid is gone. The pH stays low for a long time, and then it jumps. Why?

- **Level:** 2, from about 15 years old
- **Chemistry:** strong acids, titration, pH
- **Java:** loops and SimpleChart
- **You get:** an empty file. You design the program yourself.

## The chemistry

pH tells you how acidic a solution is. Pure water has pH 7. A strong acid of 0.10 mol/L has pH 1.

Take 25 mL of 0.10 mol/L hydrochloric acid. Add 0.10 mol/L sodium hydroxide, 1 mL at a time.

As long as some acid is left, the leftover acid decides the pH. The volume grows, so the pH creeps up a little. At 25 mL the acid is gone, and the pH is 7. One extra millilitre makes the solution basic, and the pH jumps to about 11. That is the cliff.

`Solutions.titrationPh` calculates the pH after you have added a volume of base.

## Step 1: the start, the middle and the jump

Print the pH at 0 mL, 25 mL and 26 mL. You should see about 1, then 7, then a number above 11.

## Step 2: every millilitre

Make a loop from 0 to 50 mL. Print the pH after each millilitre. Where does it jump?

## Step 3: draw it

Plot the pH against the volume of base, with [`SimpleChart`](../../drawing_a_chart.md). pH has no unit, so you add it as a dimensionless number:

```java
chart.addPoint("Titration", volume, ph.asDimensionless());
```

<details>
<summary>What the chart should look like</summary>

A line that stays low, then climbs a little, then jumps almost straight up around 25 mL, and then stays high.

</details>

## Extra challenges

- What happens if the base is 0.20 mol/L instead of 0.10 mol/L? Where is the cliff then?
- What happens if you start with 50 mL of acid?

Finished, or really stuck? There is a solution as well. Ask your parent or teacher: [this is where they find it](https://github.com/markhm/vant-hoff-chemistry#for-parents-and-teachers).

**Next:** [The mystery white powder](../3_mystery_white_powder/mystery_white_powder.md).
