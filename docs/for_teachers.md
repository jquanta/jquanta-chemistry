# For teachers

**Ten exercises in which students discover chemistry by programming it. This page helps you choose one, prepare it and discuss it.**

They work for chemistry lessons in which students can program a little, and for programming lessons that need a real question. If you help somebody at home, this page is for you as well.

## Where to start

- **They are new to Java:** begin with [What are you made of?](../exercises/docs/level-1/1_what_are_you_made_of/what_are_you_made_of.md), and do the first four exercises in order.
- **They know some Java:** do the first exercise to learn how quantities work, then choose what fits your lesson.

Every exercise begins with a question. Hints and answers are folded, so students decide for themselves when they need one. Let them write down a guess before they calculate anything.

## Why Java checks the units

In these exercises, a mass is not just a number. Every quantity has its own type, such as `Mass`, `AmountOfSubstance` and `Volume`. Students who multiply a mass by a volume get an error right away. That is the same check as working out the units on paper, but nobody can skip it.

The types come from [DJUnits](https://djunits.org/manual/). The chemistry wrappers `MolarMass` and `Concentration` keep `g/mol` and `mol/L` just as strict.

## Choose an exercise

The ages are a hint, not a rule.

### Level 1: from about 13 years old

| Exercise | Chemistry | Java | Stop after |
|---|---|---|---|
| [1. What are you made of?](../exercises/docs/level-1/1_what_are_you_made_of/what_are_you_made_of.md) | Mass fraction, mole, Avogadro | Variables, methods | Step 2 |
| [2. Search the periodic table](../exercises/docs/level-1/2_search_the_periodic_table/search_the_periodic_table.md) | Periodic trends, density | Loops, lists | Step 3 |
| [3. Petrol and exhaust](../exercises/docs/level-1/3_petrol_and_exhaust/petrol_and_exhaust.md) | Balancing, conservation of mass | Using the library | Step 2 |
| [4. Baking soda balloon](../exercises/docs/level-1/4_baking_soda_balloon/baking_soda_balloon.md) | Limiting reagent, gas law | Combining formulas | Step 2 |

### Level 2: from about 15 years old

| Exercise | Chemistry | Java | Stop after |
|---|---|---|---|
| [5. The better lemon battery](../exercises/docs/level-2/1_the_better_lemon_battery/the_better_lemon_battery.md) | Electrode potentials | A loop in a loop | Step 2 |
| [6. Drop by drop](../exercises/docs/level-2/2_drop_by_drop/drop_by_drop.md) | Titration, pH | Charts | Step 2 |
| [7. Mystery white powder](../exercises/docs/level-2/3_mystery_white_powder/mystery_white_powder.md) | Mass percent, formulas | Best-match search | Step 2 |
| [8. Instant cold pack](../exercises/docs/level-2/4_instant_cold_pack/instant_cold_pack.md) | Enthalpy, `q = mcΔT` | Combining formulas | Step 2 |

### Level 3: from about 17 years old

| Exercise | Chemistry | Java | Stop after |
|---|---|---|---|
| [9. Breathing on Mars](../exercises/docs/level-3/1_breathing_on_mars/breathing_on_mars.md) | Electrolysis, Faraday | Designing a program | Step 2 |
| [10. Descaling the kettle](../exercises/docs/level-3/2_descaling_the_kettle/descaling_the_kettle.md) | Acid-carbonate reaction | Designing a program | Step 2 |

## Do it for real

| Exercise | What you do | What you need |
|---|---|---|
| Baking soda balloon | Inflate a balloon on a bottle | Baking soda, vinegar, bottle, balloon |
| Drop by drop | Titrate if your school has a burette, or follow the chart | Acid, base, indicator |
| Instant cold pack | Dissolve ammonium nitrate in water | Thermometer, scales |
| Descaling the kettle | Look at limescale, don't drink the vinegar afterwards | Kettle, vinegar |

**Take care:** vinegar and baking soda are kitchen chemicals, but nobody drinks the mixture. Ammonium nitrate is an oxidizer: use a school cold pack, or a teacher demonstration, not a large amount at home.

## Questions to discuss

- **Petrol and exhaust:** the exhaust weighs more than the petrol. Where does the extra mass come from?
- **Drop by drop:** why does pH hardly change, and then jump?
- **The better lemon battery:** lithium gives a high voltage. Why is a lithium battery still small and light?
- **Mystery white powder:** two powders can have similar percentages. How sure is the program?

## Answers and solutions

**The answers are on the exercise pages**, folded. Better ask students to explain their program.

**The complete programs** are in `exercises/src/main/java/vanthoff/exercises/solutions`. They show one way to do it. A program that looks very different can be just as good.

The starter tests of the first exercises are switched off, so students can switch them on themselves.

## Use and change it

Everything is free under the BSD 3-Clause license. The formulas are simple models, and the exercises say what they leave out.
