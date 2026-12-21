# The architecture

There are layers. A layer never uses the ones above it.

![Programs at the top, the chemistry library and SimpleChart in the middle, and DJUnits as the foundation](architecture.svg)

## The layers

| Layer | What it knows | Where it lives |
|---|---|---|
| **Programs** | The question, such as "How much carbon dioxide comes out of 37 kg of petrol?" | `jquanta.chemistry.exercises` |
| **Formula modules** | Stoichiometry, gases, solutions, heat and electrochemistry | `jquanta.chemistry.stoichiometry` and its neighbours |
| **Chemical model** | Elements, formulas, samples, solutions and reactions | `elements`, `formula`, `matter`, `reaction` |
| **Chemistry quantities** | Molar mass, concentration, molar energy and pH | `jquanta.chemistry.quantities` |
| **Foundation** | What a mass is, and that a mass divided by a molar mass is an amount of substance | The DJUnits library |

The first exercises of level 1 can already use `Element` and `Formula`. Finding the calculation is still the exercise.

## From question to answer

How heavy are two moles of water?

1. **The program** asks the question:

   ```java
   Formula water = Formula.of("H2O");
   Mass mass = water.molarMass().multiply(new AmountOfSubstance(2, AmountOfSubstance.Unit.mol));
   ```

2. **The formula** adds the atomic weights: 2 × 1.008 + 15.999 = 18.015 g/mol.

3. **The quantity wrapper** multiplies by 2 mol and returns a `Mass` of 36.03 g.

4. **DJUnits** watches the units. A molar mass times an amount of substance is a mass.

## Java checks the chemistry

DJUnits has `Mass`, `Volume` and `AmountOfSubstance`, but not `g/mol` or `mol/L` as named types. The records `MolarMass`, `Concentration`, `MolarEnergy` and `Ph` fill that gap. They are thin: they keep the unit, and they offer the multiplications that chemistry needs.

Java can't catch everything:

- **Plain numbers** have no unit. If you forget that octane makes 8 CO2, the unit of the answer is still a mass.
- **String formulas** such as `Formula.of("H2O")` are checked when the program runs. The builder `Formula.of(Element.H, 2, Element.O, 1)` is checked while you type.

## Where do constants live?

1. **Look in DJUnits first.** Avogadro's number and Boltzmann's constant are there.
2. **Does it belong to an element?** Then it is in `Element`.
3. **Is it the same everywhere?** Put it in `ChemicalConstants`.
4. **Never write down how to convert units.** DJUnits does that for you.

## Adding a formula

1. Choose the class it belongs to, or make a new one in a package of `jquanta.chemistry`.
2. Let it take quantities and return a quantity.
3. Write the formula in the comment, and say when it does not work.
4. Test it with an answer that you calculated by hand.

## Two modules

- **`lib`** is the library. It needs nothing but DJUnits. For Maven, its name is `jquanta-chemistry`.
- **`exercises`** has the exercises and the examples. It needs the library and `jquanta-common`.

`SimpleChart` is not in this project. It is in `jquanta-common`, so that all subjects can use it. JFreeChart comes with it, and Maven downloads both.

So you can use the formulas in your own program, without getting the charts and the exercises too. That is why `lib` does not use `jquanta-common`.

## Packages

Every subject has its own package. Packages may use each other, but never in a circle. `ArchitectureTest` fails if there is a circle.

The package `internal` has helpers for exact fractions, equation balancing and temperatures. They are public because other packages need them, but they are not meant for your own program.
