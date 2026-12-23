# For teachers: choose a chemistry exercise

**Eleven exercises in which students discover chemistry by programming it. This page helps you choose one, prepare it and discuss it.**

**Read first:** [For teachers](https://jquanta.dev/docs/for_teachers.html) tells you what is the same for every subject: how an exercise works, why Java checks the units, and what your school computers need.

**On this page:** [Where to start](#where-to-start) · [Choose an exercise](#choose-an-exercise) · [Do it for real](#do-it-for-real) · [Questions to discuss](#questions-to-discuss) · [Solutions and tests](#solutions-and-tests)

## Where to start

- **They are new to Java:** begin with [What are you made of?](../exercises/docs/level-1/1_what_are_you_made_of/what_are_you_made_of.md), and do the first four exercises in order.
- **They know some Java:** do the first exercise to learn how quantities work, then choose what fits your lesson.

## Choose an exercise

*Maths* is what students need besides adding, subtracting, multiplying and dividing. Short on time? After the step in the last column, they have a complete result.

### Level 1: from about 13 years old

| Exercise | Chemistry | Java | Maths | Stop after |
|---|---|---|---|---|
| [1. What are you made of?](../exercises/docs/level-1/1_what_are_you_made_of/what_are_you_made_of.md) | Mass fraction, mole, Avogadro | Variables, methods | Percentages, very large numbers | Step 2 |
| [2. Search the periodic table](../exercises/docs/level-1/2_search_the_periodic_table/search_the_periodic_table.md) | Periodic trends, density | Loops, lists | Nothing else | Step 3 |
| [3. Petrol and exhaust](../exercises/docs/level-1/3_petrol_and_exhaust/petrol_and_exhaust.md) | Balancing, conservation of mass | Using the library | Ratios | Step 2 |
| [4. Baking soda balloon](../exercises/docs/level-1/4_baking_soda_balloon/baking_soda_balloon.md) | Limiting reagent, gas law | Combining formulas | Nothing else | Step 2 |

**Do this first:** What are you made of?, because it explains what a mole is.

### Level 2: from about 15 years old

| Exercise | Chemistry | Java | Maths | Stop after |
|---|---|---|---|---|
| [1. The better lemon battery](../exercises/docs/level-2/1_the_better_lemon_battery/the_better_lemon_battery.md) | Electrode potentials | A loop in a loop | Negative numbers | Step 2 |
| [2. Drop by drop](../exercises/docs/level-2/2_drop_by_drop/drop_by_drop.md) | Titration, pH | Charts | Reading a chart | Step 2 |
| [3. Mystery white powder](../exercises/docs/level-2/3_mystery_white_powder/mystery_white_powder.md) | Mass percent, formulas | Best-match search | Percentages, squares | Step 2 |
| [4. Instant cold pack](../exercises/docs/level-2/4_instant_cold_pack/instant_cold_pack.md) | Enthalpy, `q = mcΔT` | Combining formulas | Nothing else | Step 2 |
| [5. Lactose-free milk](../exercises/docs/level-2/5_lactose_free_milk/lactose_free_milk.md) | Enzymes, katal, Michaelis-Menten | Loops of small steps, a search, charts | Ratios, a power for Q10 | Step 3 |

### Level 3: from about 17 years old

| Exercise | Chemistry | Java | Maths | Stop after |
|---|---|---|---|---|
| [1. Breathing on Mars](../exercises/docs/level-3/1_breathing_on_mars/breathing_on_mars.md) | Electrolysis, Faraday | Designing a program | Ratios | Step 2 |
| [2. Descaling the kettle](../exercises/docs/level-3/2_descaling_the_kettle/descaling_the_kettle.md) | Acid-carbonate reaction | Designing a program | Ratios | Step 2 |

**Do these first:** it helps to do Petrol and exhaust before both, and Baking soda balloon before Descaling the kettle.

## Do it for real

| Exercise | What you do | What you need |
|---|---|---|
| Baking soda balloon | Inflate a balloon on a bottle | Baking soda, vinegar, bottle, balloon |
| Drop by drop | Titrate if your school has a burette, or follow the chart | Acid, base, indicator |
| Instant cold pack | Dissolve ammonium nitrate in water | Thermometer, scales |
| Lactose-free milk | Put lactase drops in one glass of milk and nothing in another, and keep both in the fridge. After a day, which one tastes sweeter? | Lactase drops from a pharmacy, milk, two glasses |
| Descaling the kettle | Look at limescale, don't drink the vinegar afterwards | Kettle, vinegar |

**Take care:** vinegar and baking soda are kitchen chemicals, but nobody drinks the mixture. Ammonium nitrate is an oxidizer: use a school cold pack, or a teacher demonstration, not a large amount at home. For the milk, keep both glasses in the fridge: milk that has stood warm for hours is not for drinking.

## Questions to discuss

- **Petrol and exhaust:** the exhaust weighs more than the petrol. Where does the extra mass come from?
- **Drop by drop:** why does pH hardly change, and then jump?
- **The better lemon battery:** lithium gives a high voltage. Why is a lithium battery still small and light?
- **Mystery white powder:** two powders can have similar percentages. How sure is the program?
- **Lactose-free milk:** half of the lactose is split in 14 hours. Why does the other half take almost twice as long?

## Solutions and tests

The complete programs are on a separate branch on GitHub, with the name `solutions`. Students who download the project don't have them.

- [See the solutions](https://github.com/jquanta/jquanta-chemistry/tree/solutions/exercises/src/main/java/jquanta/chemistry/exercises), in a folder for each level
- [See their tests](https://github.com/jquanta/jquanta-chemistry/tree/solutions/exercises/src/test/java/jquanta/chemistry/exercises): on that branch, all tests are switched on
- [Download everything with the solutions](https://github.com/jquanta/jquanta-chemistry/archive/refs/heads/solutions.zip), to run them yourself

The starter tests of the first exercises are switched off, so students can switch them on themselves.

[What it cannot do](https://github.com/jquanta/jquanta-chemistry#what-it-cannot-do) lists the most important limits of the formulas.
