# Search the periodic table

**Which elements are liquid at room temperature, which metal is densest, and which metals float on water?**

![The periodic table with mercury and bromine marked](table.svg)

The periodic table has 118 elements. You could look them up one by one. Or you could let a program search all of them, and keep only the ones that match.

- **Level:** 1, from about 13 years old
- **Chemistry:** periodic table, density, melting and boiling point
- **Java:** loops, lists and `if`
- **You get:** a program with empty methods.

You are going to search all 118 elements with a loop, instead of looking them up one by one.

## The chemistry

An element is liquid if it has melted, but has not yet boiled. At 25 °C that is true for mercury and bromine. Gallium melts at about 30 °C, so it is still solid in a cool room.

Density tells you if a metal floats. Water has a density of 1 g/cm³. Lithium, sodium and potassium are lighter than that. They float, and they react with the water, so don't try this at home.

The densest metal in our table is osmium: 22.59 g/cm³. A cube of osmium the size of a sugar cube would feel surprisingly heavy.

## Before you start

1. Open `exercises/src/main/java/jquanta/chemistry/exercises/level1/SearchThePeriodicTable.java`.
2. Run it. The lists are still empty, and the densest metal is `null`.

There is a test file as well: `SearchThePeriodicTableTest.java`. Switch a test on when you start a step.

## Step 1: liquids

Loop over `Element.values()`. Keep an element if `isLiquidAt(ROOM)` is true.

<details>
<summary>Hint for the loop</summary>

```java
List<Element> liquids = new ArrayList<>();
for (Element element : Element.values()) {
    if (element.isLiquidAt(ROOM)) {
        liquids.add(element);
    }
}
return liquids;
```

</details>

You should find mercury and bromine.

## Step 2: the densest metal

Keep the metal with the highest density. Skip elements whose density we do not know: `hasDensity()`. Skip elements that are not metals: `isMetal()`.

<details>
<summary>Hint</summary>

Begin with `densest = null`. If you find a metal that is denser than the one you have, replace it.

</details>

## Step 3: metals that float

Keep metals with a density smaller than water. Water is `new Density(1, Density.Unit.g_cm3)`.

<details>
<summary>The answer</summary>

Lithium, sodium and potassium. Rubidium and caesium float as well, but they are so reactive that school books often leave them out of the kitchen experiment.

</details>

## Extra challenges

- Which elements are gases at room temperature? An element is a gas if it has already boiled.
- Which element has the highest melting point in our table? Skip the ones we don't know.

Finished, or really stuck? There is a solution as well. Ask your parent or teacher: [this is where they find it](https://github.com/markhm/vant-hoff-chemistry#for-parents-and-teachers).

Next exercise: [A tank of petrol vs. its exhaust](../3_petrol_and_exhaust/petrol_and_exhaust.md)
