# For teachers: choose a chemistry exercise

**Eleven exercises in which students discover chemistry by programming it. This page helps you choose one, prepare it and discuss it.**

**Read first:** [For teachers and parents](https://jquanta.dev/docs/for_teachers.html) has everything that is the same for every subject: how you can help, how to install it, and what the three levels mean.

**On this page:** [Where to start](#where-to-start) · [What it covers](#what-it-covers) · [Choose an exercise](#choose-an-exercise) · [Do it for real](#do-it-for-real) · [Questions to discuss](#questions-to-discuss) · [Solutions and tests](#solutions-and-tests)

## Where to start

- **They are new to Java:** begin with [What are you made of?](../exercises/docs/level-1/1_what_are_you_made_of/what_are_you_made_of.md), and do the first four exercises in order.
- **They know some Java:** do the first exercise to learn how quantities work, then choose what fits your lesson.

## What it covers

The topics in this table are close to those of the [IB Diploma](https://www.ibo.org/globalassets/new-structure/recognition/pdfs/dp_sciences_chemistry_subject-brief_jan_2022_e.pdf), because schools in many countries use it. Your own curriculum may put them in another order. An exercise shows one part of a topic, and doesn't replace a chapter.

| Topic | Exercises | In the library |
|---|---|---|
| Atoms and the mole | [What are you made of?](../exercises/docs/level-1/1_what_are_you_made_of/what_are_you_made_of.md) | `Element`, `Isotope`, `MolarMass` |
| The periodic table | [Search the periodic table](../exercises/docs/level-1/2_search_the_periodic_table/search_the_periodic_table.md) | `Element`, `ElementCategory` |
| Formulas and mass percent | [Mystery white powder](../exercises/docs/level-2/3_mystery_white_powder/mystery_white_powder.md) | `Formula`, `Compound` |
| Balancing, and how much you get | [Petrol and exhaust](../exercises/docs/level-1/3_petrol_and_exhaust/petrol_and_exhaust.md), [Baking soda balloon](../exercises/docs/level-1/4_baking_soda_balloon/baking_soda_balloon.md), [Breathing on Mars](../exercises/docs/level-3/1_breathing_on_mars/breathing_on_mars.md) | `Reaction`, `Stoichiometry` |
| Gases | [Baking soda balloon](../exercises/docs/level-1/4_baking_soda_balloon/baking_soda_balloon.md), [Descaling the kettle](../exercises/docs/level-3/2_descaling_the_kettle/descaling_the_kettle.md) | `GasLaws` |
| Energy in reactions | [Instant cold pack](../exercises/docs/level-2/4_instant_cold_pack/instant_cold_pack.md) | `Thermochemistry` |
| How fast a reaction goes | [Lactose-free milk](../exercises/docs/level-2/5_lactose_free_milk/lactose_free_milk.md) | `EnzymeKinetics` |
| Acids and bases | [Drop by drop](../exercises/docs/level-2/2_drop_by_drop/drop_by_drop.md), [Descaling the kettle](../exercises/docs/level-3/2_descaling_the_kettle/descaling_the_kettle.md) | `Solutions`, `Ph` |
| Electrons that move: batteries and electrolysis | [The better lemon battery](../exercises/docs/level-2/1_the_better_lemon_battery/the_better_lemon_battery.md), [Breathing on Mars](../exercises/docs/level-3/1_breathing_on_mars/breathing_on_mars.md) | `Electrochemistry` |
| **Not yet** | Bonds between atoms, the shape of molecules, chemical equilibrium, weak acids, entropy, organic chemistry |  |

## Choose an exercise

*Maths* is what students need besides adding, subtracting, multiplying and dividing. Short on time? After the step in the last column, they have a complete result.

### Level 1: from about 13 years old

| Exercise | Chemistry | Java | Maths | Stop after |
|---|---|---|---|---|
| [1. What are you made of?](../exercises/docs/level-1/1_what_are_you_made_of/what_are_you_made_of.md) | Mole, molar mass, Avogadro | Variables, methods | Percentages, powers of ten | Step 2 |
| [2. Search the periodic table](../exercises/docs/level-1/2_search_the_periodic_table/search_the_periodic_table.md) | Periodic trends, density | Loops, lists | Nothing else | Step 3 |
| [3. Petrol and exhaust](../exercises/docs/level-1/3_petrol_and_exhaust/petrol_and_exhaust.md) | Balancing, conservation of mass | Using the library | Ratios | Step 3 |
| [4. Baking soda balloon](../exercises/docs/level-1/4_baking_soda_balloon/baking_soda_balloon.md) | Limiting reagent, gas law | Combining formulas, `if` | Ratios | Step 3 |

**Do this first:** What are you made of?, because it explains what a mole is.

### Level 2: from about 15 years old

| Exercise | Chemistry | Java | Maths | Stop after |
|---|---|---|---|---|
| [1. The better lemon battery](../exercises/docs/level-2/1_the_better_lemon_battery/the_better_lemon_battery.md) | Electrode potentials, Faraday's constant | A loop in a loop | Negative numbers | Step 1 |
| [2. Drop by drop](../exercises/docs/level-2/2_drop_by_drop/drop_by_drop.md) | Titration, pH | A `while` loop, charts | Powers of ten | Step 3 |
| [3. Mystery white powder](../exercises/docs/level-2/3_mystery_white_powder/mystery_white_powder.md) | Mass percent, isomers | Best-match search, chance | Percentages, square root | Step 4 |
| [4. Instant cold pack](../exercises/docs/level-2/4_instant_cold_pack/instant_cold_pack.md) | Heat of solution, `q = mcΔT`, solubility | An `enum`, combining formulas | Negative numbers | Step 3 |
| [5. Lactose-free milk](../exercises/docs/level-2/5_lactose_free_milk/lactose_free_milk.md) | Enzymes, katal, Michaelis-Menten | Loops of small steps, a search, charts | Ratios, a power for Q10 | Step 3 |

### Level 3: from about 17 years old

| Exercise | Chemistry | Java | Maths | Stop after |
|---|---|---|---|---|
| [1. Breathing on Mars](../exercises/docs/level-3/1_breathing_on_mars/breathing_on_mars.md) | Electrolysis, Faraday, Sabatier reaction | Designing a program | Ratios | Step 4 |
| [2. Descaling the kettle](../exercises/docs/level-3/2_descaling_the_kettle/descaling_the_kettle.md) | Hard water, carbonates and acids, solubility | Designing a program | Ratios | Step 3 |

**Do these first:** it helps to do Petrol and exhaust before both, and Baking soda balloon before Descaling the kettle.

## Do it for real

| Exercise | What you do | What you need |
|---|---|---|
| Baking soda balloon | Inflate a balloon on a bottle with 1, 2, 4 and 8 grams of baking soda, and measure around it | Baking soda, vinegar, bottle, balloons, kitchen scale, string |
| The better lemon battery | Measure the voltage of a lemon with different metals. Don't eat the lemon afterwards | Lemon, zinc nail, copper coin, magnesium strip, multimeter |
| Drop by drop | Titrate if your school has a burette, or follow the chart | Acid, base, indicator |
| Instant cold pack | Dissolve table salt and potassium chloride in water, and compare. Add ammonium nitrate only as a demonstration | Thermometer, scales, low-sodium salt from a shop |
| Lactose-free milk | Put lactase drops in one glass of milk and nothing in another, and keep both in the fridge. After a day, which one tastes sweeter? | Lactase drops from a pharmacy, milk, two glasses |
| Descaling the kettle | Put a piece of eggshell or chalk in vinegar, and weigh what is left | Eggshell, vinegar, scales |

**Take care:** vinegar and baking soda are kitchen chemicals, but nobody drinks the mixture. Ammonium nitrate is an oxidizer: use a school cold pack, or a teacher demonstration, not a large amount at home. For the milk, keep both glasses in the fridge: milk that has stood warm for hours is not for drinking.

## Questions to discuss

- **What are you made of?:** oxygen, hydrogen and carbon can all be the right answer. How is that possible?
- **Petrol and exhaust:** ask for the guesses first. Who said less than 37 kg, and why? Do this before they start.
- **Baking soda balloon:** what do you have to change to get a bigger balloon, and what doesn't help?
- **Drop by drop:** compare the lines that everybody drew on paper. Is the jump in the glass, or in the way we count?
- **The better lemon battery:** is there electricity in a lemon?
- **Mystery white powder:** the program always gives a name. When should you not believe it?
- **Instant cold pack:** one salt looked like the winner, and made the pack hot. How could you have seen it earlier?
- **Lactose-free milk:** half of the lactose is split in 14 hours. Why does the other half take almost twice as long?
- **Breathing on Mars:** let everybody defend their own design. Which one would you trust with your life?

## Solutions and tests

The complete programs are on the branch `solutions`: [see the solutions](https://github.com/jquanta/jquanta-chemistry/tree/solutions/exercises/src/main/java/jquanta/chemistry/exercises), in a folder for each level, [see their tests](https://github.com/jquanta/jquanta-chemistry/tree/solutions/exercises/src/test/java/jquanta/chemistry/exercises), or [download everything](https://github.com/jquanta/jquanta-chemistry/archive/refs/heads/solutions.zip) to run them yourself.

**Tests for students:** all four exercises of level 1 come with tests that students switch on themselves.

[What it cannot do](https://github.com/jquanta/jquanta-chemistry#what-it-cannot-do) lists the most important limits of the formulas.
