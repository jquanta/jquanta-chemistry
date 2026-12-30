# JQuanta Chemistry

**Learn and play with chemistry, in Java.** Exercises to discover chemistry and programming, and a library of formulas that know a mole from a gram.

```java
Formula water = Formula.of("H2O");
Mass mass = water.molarMass().multiply(new AmountOfSubstance(2, AmountOfSubstance.Unit.mol));
System.out.println(mass.format(Mass.Unit.g)); // how heavy two moles of water are
```

The formulas are easy to read, and you can try them in a few lines. They are made for learning.

Part of [Learn and play with science, in Java](https://jquanta.dev/), together with [JQuanta Physics](https://jquanta.dev/physics/), [JQuanta Biology](https://jquanta.dev/biology/) and [JQuanta Maths](https://jquanta.dev/maths/). All of them are strongly typed, and use Java 25.

The code is at [github.com/jquanta/jquanta-chemistry](https://github.com/jquanta/jquanta-chemistry). The website is [jquanta.dev/chemistry](https://jquanta.dev/chemistry/).

**Contents:** [Background](#background) · [Getting started](#getting-started) · [What is in the library](#what-is-in-the-library) · [Concepts](#concepts) · [Architecture](#architecture) · [Examples](#examples) · [Exercises](#exercises) · [What it cannot do](#what-it-cannot-do)

## Background

In school chemistry, the hard part is often not the reaction. It is the conversion: grams to moles, moles to liters of gas, moles per liter to pH. If a program stores all of those as plain numbers, it cannot warn you when you mix them up.

[DJUnits](https://djunits.org/manual/), made by Alexander Verbraeck and colleagues at Delft University of Technology, solves this. It is *strongly typed*: every quantity has its own type, such as `Mass`, `AmountOfSubstance` and `Volume`. This library adds chemistry on top: the periodic table, formulas, reactions, and the calculations that school chemistry needs.

A mistake such as multiplying a mass by a volume no longer compiles. And `molarMass.multiply(moles)` returns a `Mass`, not a nameless number.

### What did Jacobus van 't Hoff do for chemistry?

Jacobus van 't Hoff (1852-1911) was a Dutch chemist. He showed that chemistry is something you can imagine and calculate, not only something you can watch. He explained how the atoms around a carbon atom sit in space, and how much faster a reaction goes when it gets warmer. He also discovered that a little sugar in water follows almost the same law as a gas: pV = nRT. You use the law for gases yourself in the exercise Baking soda balloon. In 1901, he received the very first Nobel Prize in Chemistry.

## Getting started

**New to Java?** [Getting started](https://jquanta.dev/docs/getting_started.html) shows you step by step how to install everything and run your first program.

You need Java 25 or newer. For the exercises, download this repository and open it in your IDE, for example IntelliJ IDEA. There are two parts:

| Folder | What it is |
|---|---|
| [`lib`](./lib) | The library. It uses DJUnits, and the parts of JQuanta Common that calculate, such as `Fraction`. It never opens a window |
| [`exercises`](./exercises) | The exercises and examples. They use `SimpleChart` to draw charts |

- Run [`EverydayChemistry`](./exercises/src/main/java/jquanta/chemistry/exercises/examples/EverydayChemistry.java) to see what the library can do.
- Run `./mvnw test` in a terminal to check that everything works, or `.\mvnw test` on Windows. It gets [Maven](https://maven.apache.org/) for you. A few tests are skipped: they belong to the exercises, and are for you to switch on.
- Then start with the first [exercise](#exercises).

## What is in the library

Every subject has its own package in `jquanta.chemistry`.

| Package | Class | What you can calculate |
|---|---|---|
| `quantities` | `MolarMass` | Grams per mole, and the mass of a number of moles |
| | `Concentration` | Moles per liter, and the amount in a volume |
| | `MolarEnergy` | Kilojoules per mole |
| | `Ph` | How acidic a solution is |
| `elements` | `Element` | All 118 elements, with mass, density, melting point and more |
| | `Isotope` | Carbon-14, uranium-235, and other isotopes, with half-lives |
| `formula` | `Formula` | Read `Ca(OH)2`, count atoms, find molar mass and mass fractions |
| | `Compound` | Water, salt, sugar, baking soda, chalk and other common substances |
| `matter` | `Sample` | A portion of a substance, as mass or as moles |
| | `Solution` | A solute in a volume, at a concentration |
| `reaction` | `Reaction` | Balance an equation, and check that atoms and charge are conserved |
| `stoichiometry` | `Stoichiometry` | Limiting reagent, theoretical yield and percent yield |
| `gases` | `GasLaws` | `pV = nRT`, molar volume and partial pressures |
| `solutions` | `Solutions` | Dilution, pH of strong acids and bases, titrations |
| `thermochemistry` | `Thermochemistry` | `q = m c ΔT` and reaction enthalpy |
| `kinetics` | `EnzymeKinetics` | How fast an enzyme works: katal and Michaelis-Menten |
| `electrochemistry` | `Electrochemistry` | Cell voltage, electrode potentials and Faraday's law |

`jquanta.chemistry.ChemicalConstants` has the constants that DJUnits does not have, such as Faraday's constant written as a charge per mole.

## Concepts

**Quantities in, quantities out.** You give a formula a `Mass` in any unit you like, and you get an `AmountOfSubstance`. You never have to convert grams to kilograms yourself.

**Java checks the chemistry.** `molarMass.multiply(moles)` returns a `Mass`. `concentration.multiply(volume)` returns an `AmountOfSubstance`. If you swap them, it doesn't compile.

**Formulas in two ways.** `Formula.of("Ca(OH)2")` is how chemists write. `Formula.of(Element.H, 2, Element.O, 1)` is checked while you type.

**Better no answer than a wrong one.** An unknown density of oganesson, or a reaction that cannot be balanced, gives an error that explains why.

**Every formula is tested.** The tests compare with answers that you can calculate by hand: water is 18.015 g/mol, one mole of gas fills 22.4 liters at 0 °C, and zinc with copper gives 1.10 V.

## Architecture

There are layers: programs ask the question, the chemical model knows substances, the formula modules know the calculations, and DJUnits knows quantities and units.

![Programs at the top, the chemistry library and JQuanta Common in the middle, and DJUnits as the foundation](./docs/architecture.svg)

The library uses DJUnits, and the parts of JQuanta Common that calculate. [Inside the chemistry library](./docs/architecture.md) tells you more. [The architecture](https://jquanta.dev/docs/architecture.html) of all subjects is on our website, with how to add a formula.

## Examples

### From a formula to a mass

```java
Formula bakingSoda = Formula.of("NaHCO3");
Mass spoon = new Mass(5, Mass.Unit.g);
AmountOfSubstance amount = bakingSoda.molarMass().amountIn(spoon);
```

### Balancing a reaction

```java
Reaction burning = Reaction.unbalanced("C8H18 + O2", "CO2 + H2O").balance();
System.out.println(burning); // 2 C8H18 + 25 O2 -> 16 CO2 + 18 H2O
```

### A balloon of carbon dioxide

```java
AmountOfSubstance gas = GasLaws.amount(new Pressure(1, Pressure.Unit.atm),
        new Volume(1, Volume.Unit.L), new Temperature(20, Temperature.Unit.degC));
```

[`EverydayChemistry`](./exercises/src/main/java/jquanta/chemistry/exercises/examples/EverydayChemistry.java) puts several of these together, and draws the melting points of the first 20 elements.

## Exercises

From easy to difficult. In the first one, only the calculations are missing. In the last ones, you start with an empty file. The `.html` version looks best in your browser.

### Level 1: from about 13 years old

You need to know what a mole is, or somebody who can help you start. The age is only a hint: if you are curious, just try.

1. [What are you made of?](./exercises/docs/level-1/1_what_are_you_made_of/what_are_you_made_of.md) - Which kind of atom do you have the most of, and how many of them are there?
2. [Search the periodic table](./exercises/docs/level-1/2_search_the_periodic_table/search_the_periodic_table.md) - There are 118 elements. How many of them are liquid in your room?
3. [Petrol and exhaust](./exercises/docs/level-1/3_petrol_and_exhaust/petrol_and_exhaust.md) - A car burns 37 kg of petrol. How heavy is what comes out of the exhaust?
4. [Inflate a balloon with baking soda](./exercises/docs/level-1/4_baking_soda_balloon/baking_soda_balloon.md) - You use twice as much baking soda. Do you get twice as much gas?

### Level 2: from about 15 years old

You combine several formulas, write your own tests, and get fewer hints.

1. [The better lemon battery](./exercises/docs/level-2/1_the_better_lemon_battery/the_better_lemon_battery.md) - Which metals make the best battery, and where does its energy come from?
2. [Drop by drop](./exercises/docs/level-2/2_drop_by_drop/drop_by_drop.md) - You add a base to an acid, drop by drop. How does the pH change?
3. [The mystery white powder](./exercises/docs/level-2/3_mystery_white_powder/mystery_white_powder.md) - A lab tells you which elements are in a white powder. Can you always say what it is?
4. [Instant cold pack](./exercises/docs/level-2/4_instant_cold_pack/instant_cold_pack.md) - Which salt makes the best cold pack?
5. [Lactose-free milk](./exercises/docs/level-2/5_lactose_free_milk/lactose_free_milk.md) - How much lactase makes a liter of milk lactose-free, and why is the last bit so slow?

### Level 3: from about 17 years old

No single formula gives the answer, so you design the whole program yourself.

1. [Breathing on Mars](./exercises/docs/level-3/1_breathing_on_mars/breathing_on_mars.md) - How many solar cells and how big a tank do four astronauts need, also in a dust storm?
2. [Descaling the kettle](./exercises/docs/level-3/2_descaling_the_kettle/descaling_the_kettle.md) - How often must you clean your kettle, and what is the best way to do it?

### Good to know

[Drawing a chart](./exercises/docs/drawing_a_chart.md) explains how to show periodic trends and titration curves.

The exercises are written in Markdown. After changing one, or a page in `docs`, run `exercises/docs/make-html.sh` to update the `.html` version.

### For parents and teachers

[For teachers](./docs/for_teachers.md) helps you to choose an exercise, prepare it and discuss it.

There is a solution for every exercise. To make cheating a bit less easy, they are not in this download, but on a separate branch: [`solutions`](https://github.com/jquanta/jquanta-chemistry/tree/solutions/exercises/src/main/java/jquanta/chemistry/exercises).

## What it cannot do

- **Plain numbers are not checked.** If you forget a coefficient, the unit can still be right. That is why there are tests.
- **The formulas are simple models.** Ideal gases, strong acids, and standard electrode potentials. Real vinegar is a weak acid, and a real lemon cell gives less than the table value.
- **The data are school values.** Atomic weights follow IUPAC. Densities and melting points are typical published values, not a full handbook.
- **This is not a research toolkit.** There are no molecular graphs, spectra or 3D structures. For that, look at the Chemistry Development Kit.

## Thanks and sources

Made as a sibling of JQuanta Physics, in the same spirit: chemistry for everybody, in a language that a computer can check.

JQuanta Chemistry is built on [DJUnits](https://djunits.org/manual/) by Alexander Verbraeck, Peter Knoppers and Wouter Schakel, and draws its charts with [JFreeChart](https://www.jfree.org/jfreechart/). The website [thanks the people who made them](https://jquanta.dev/docs/about.html#acknowledgments), and has [all libraries with their licenses](https://jquanta.dev/docs/development.html#libraries).

The sources of our numbers are at the bottom of every exercise page, and in the comments of the library.

## License

[BSD 3-Clause](./LICENSE). You may use, change and share everything, as long as you keep the copyright notice.
