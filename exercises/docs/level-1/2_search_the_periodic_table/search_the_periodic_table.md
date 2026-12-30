# Search the periodic table

**There are 118 elements. How many of them are liquid in your room?**

![The periodic table with all 118 elements](table.svg)

Iron is solid. Oxygen is a gas. But which elements are liquid, just like water? You can look them up one by one. Or you let a program search all 118 elements, and it is finished before you can blink.

- **Level:** 1, from about 13 years old
- **Chemistry:** the periodic table, melting and boiling, density
- **Java:** loops, lists and `if`
- **You get:** a program with empty methods.

**Guess first:** how many elements are liquid at 25 °C? More than 50, about 20, or fewer than 5?

## The chemistry

- **Solid, liquid or gas?** An element is liquid if it is warmer than its *melting point* and colder than its *boiling point*. For water, that is between 0 and 100 °C.
- **Does it float?** The *density* tells you how heavy 1 cubic centimeter is. Water is 1 gram. A thing that is lighter than that floats, and a thing that is heavier sinks.

## Before you start

1. Open `exercises/src/main/java/jquanta/chemistry/exercises/level1/SearchThePeriodicTable.java`.
2. Run it. The lists are still empty, and the densest metal is `null`.

There is a test file as well: `SearchThePeriodicTableTest.java`. Switch a test on when you start a step.

## Step 1: which elements are liquid?

Finish `liquidsAt`. Start with an empty list. Look at all elements in a loop, and add those that are liquid at this temperature.

<details>
<summary>Hint</summary>

`Element.values()` gives all 118 elements.

```java
List<Element> liquids = new ArrayList<>();
for (Element element : Element.values()) {
    if (element.isLiquidAt(temperature)) {
        // add it to the list
    }
}
return liquids;
```

</details>

Then try a hot summer day of 30 °C, and a desert of 40 °C. You can write `liquidsAt(celsius(30))`. What changes?

<details>
<summary>The answer</summary>

| Temperature | Liquid elements |
|---|---|
| 25 °C | 2: bromine and mercury |
| 30 °C | 5: gallium, cesium and francium join them |
| 40 °C | 6: rubidium too |

Only 2 of the 118! Gallium melts at 29.8 °C, and your hand is warmer than that. So a piece of gallium melts while you hold it.

</details>

## Step 2: which metal is the densest?

Finish `densestMetal`. Lead is famous because it is heavy. Is it the winner?

Some elements are not metals: check that with `isMetal()`. And of some elements, nobody knows the density: check that with `hasDensity()`.

<details>
<summary>Hint</summary>

Remember the best one so far. It starts as `null`: you have not seen any metal yet.

```java
if (densest == null || element.density().gt(densest.density())) {
    densest = element;
}
```

`gt` means *greater than*.

</details>

<details>
<summary>The answer</summary>

Osmium: 22.59 grams for 1 cubic centimeter. That is twice as heavy as lead. Iridium is almost as dense, with 22.56.

A milk carton of 1 liter, filled with osmium, weighs almost 23 kg.

</details>

## Step 3: which metals float on water?

A metal that floats sounds strange. But they exist. Finish `metalsThatFloatOnWater`.

<details>
<summary>Hint</summary>

It looks a lot like step 1. The density must be less than `WATER`, and *less than* is `lt`.

</details>

<details>
<summary>The answer</summary>

Lithium, sodium and potassium. Look where they are in the periodic table: in the first column, right below each other.

Never try this. These metals react with water. They make hydrogen gas and a lot of heat, and potassium burns right away.

</details>

## Step 4: hotter and hotter

At 25 °C, 2 elements are liquid. So what happens if you make it hotter and hotter, up to 6,000 °C? Draw the line on paper first. Does it go up all the time?

Then add this to `main`:

```java
chart().show();
```

What is the highest point? Why does the line go down after that?

<details>
<summary>What the chart should look like</summary>

![The number of liquid elements against the temperature, a hill with its top at about 2,450 degrees](liquid_chart.png)

</details>

<details>
<summary>The answer</summary>

The line is a hill. At about 2,450 °C, 44 elements are liquid. When it gets hotter, more of them boil than melt, so the number goes down. At 5,500 °C only tungsten and rhenium are left. A little above that, everything is a gas.

That is hotter than you may think: the surface of the Sun is about 5,500 °C.

So your room is a special place. It is so cold that almost all metals are solid.

</details>

## How sure is this?

**From real sources:** the melting points, the boiling points and the densities.

**Our choice:** a room of 25 °C, and the normal pressure of the air. On a high mountain, things boil at a lower temperature.

**Left out:**

- Of the last 20 elements, from number 99, we don't know the boiling point. You can't find them in nature. People made them, but only a tiny bit, and they fall apart. The program leaves them out.
- Nobody has ever seen a piece of francium. Its melting point is a guess: some say 27 °C, and others say 8 °C. So maybe the right answer for your room is 3.

## Extra challenges

- Which elements are a gas in your room? How many are there?
- Which element has the highest melting point? It was used for the thin wire in old light bulbs.
- Mercury is a liquid metal. Which metals float *on mercury*? Is iron one of them?

<details>
<summary>Some answers</summary>

- 11: hydrogen, helium, nitrogen, oxygen, fluorine, neon, chlorine, argon, krypton, xenon and radon.
- Carbon, if you count all elements. It doesn't really melt at normal pressure: it turns into a gas right away. Of the metals, it is tungsten, with 3,422 °C.
- Yes, iron floats on mercury. So do lead and silver. Gold sinks.

</details>

Finished, or really stuck? There is a solution as well. Ask your parent or teacher: [this is where they find it](https://github.com/jquanta/jquanta-chemistry#for-parents-and-teachers).

## Where the numbers come from

- Melting points, boiling points and densities: Royal Society of Chemistry, [Periodic table](https://www.rsc.org/periodic-table), and the CRC Handbook of Chemistry and Physics.
- Gallium: Wikipedia, [Gallium](https://en.wikipedia.org/wiki/Gallium).
- What we don't know about francium: Wikipedia, [Francium](https://en.wikipedia.org/wiki/Francium).
- The surface of the Sun: NASA, [Sun: facts](https://science.nasa.gov/sun/facts/).

**Next:** [Petrol and exhaust](../3_petrol_and_exhaust/petrol_and_exhaust.md).
