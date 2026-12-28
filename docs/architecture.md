# Inside the chemistry library

All subjects of JQuanta are built in the same way, in layers. [The architecture](https://jquanta.dev/docs/architecture.html) shows how, what they share, and how to add a formula. This page is about what is special in chemistry.

![Programs at the top, the chemistry library and JQuanta Common in the middle, and DJUnits as the foundation](architecture.svg)

## The layers in chemistry

Between your program and DJUnits, the library itself has three layers. A layer never uses the ones above it.

| Layer | What it knows | Where it lives |
|---|---|---|
| **Programs** | The question, such as "How much carbon dioxide comes out of 37 kg of petrol?" | `jquanta.chemistry.exercises` |
| **Formula modules** | Stoichiometry, gases, solutions, heat and electrochemistry | `jquanta.chemistry.stoichiometry` and its neighbors |
| **Chemical model** | Elements, formulas, samples, solutions and reactions | `elements`, `formula`, `matter`, `reaction` |
| **Chemistry quantities** | Molar mass, concentration, molar energy and pH | `jquanta.chemistry.quantities` |
| **Foundation** | What a mass is, and that a mass divided by a molar mass is an amount of substance | The DJUnits library |

The first exercises of level 1 can already use `Element` and `Formula`. Finding the calculation is still the exercise.

## From question to answer

How heavy are two moles of water?

1. **The program** asks the question:

   ```java
   Formula water = Formula.of("H2O");
   Mass mass = water.molarMass()
           .multiply(new AmountOfSubstance(2, AmountOfSubstance.Unit.mol));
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

1. **Does DJUnits have it already?** Then use that one, such as Avogadro's number.
2. **Does it belong to an element?** Then it is in `Element`.
3. **Is it the same everywhere?** Then it is in `ChemicalConstants`.

## What comes from JQuanta Common?

What more than one subject needs exists once, in JQuanta Common. The library uses only the parts that calculate. To balance a reaction, for example, it needs exact fractions, because 1.999999 is not 2. That is the `Fraction` of JQuanta Common.

The library never opens a window: charts are for the exercises. `OnlyCalculationsTest` checks that.

## Packages

Every part of chemistry has its own package. Packages may use each other, but never in a circle. `ArchitectureTest` fails if there is a circle.

The package `internal` has helpers for equation balancing and temperatures. They are public because other packages need them, but they are not meant for your own program.
