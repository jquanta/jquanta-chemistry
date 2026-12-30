# What changed

Every version of JQuanta Chemistry, newest first. The version on top, with "Not released yet", is the one that is being made: add a line there for every change that you notice when you use it. Start a version with one sentence that sums it up: the page Development shows it on the line of that version.

## 0.3.0

Not released yet.

Ten of the eleven exercises are new inside: more to discover, clearer words, and sources on every page.

### The exercises

- Every exercise starts with a guess, and ends with how sure the answer is, answers to the extra challenges, and where the numbers come from.
- What are you made of?: a new step takes the water out of your body, and then another element wins.
- Search the periodic table: repaired a mistake. Rubidium and cesium don't float on water, they sink.
- Petrol and exhaust: you count the atoms yourself, and find out where the extra weight comes from.
- Baking soda balloon: you find out what happens with more and more baking soda, and you try it for real.
- The better lemon battery: how much energy is in a gram of metal, and what the lemon does.
- Drop by drop: you draw your own line first, and then find out why the pH jumps.
- Mystery white powder: eight powders and five jars. Two powders can't be told apart, and one jar is a trap.
- Instant cold pack: you compare six salts. One of them makes the pack hot.
- Breathing on Mars: you choose your own solar cells and oxygen tank for a dust storm.
- Descaling the kettle: where limescale comes from, how often to clean in Amsterdam and London, and vinegar against citric acid.
- Tests for students in all four exercises of level 1.

### The website

- The page Thanks and sources is gone. The website [thanks the makers of the libraries](https://jquanta.dev/docs/about.html#acknowledgments) for all subjects together, and lists [the libraries with their licenses](https://jquanta.dev/docs/development.html#libraries). Every exercise has its own sources.

### Uses

- JQuanta Common 0.7.0: in your own programs, you can fly through molecules and crystals, and watch an electron jump between its levels.

## 0.2.0 (29 December 2026)

A new exercise about lactose-free milk, and formulas for how fast an enzyme works.

### The exercises

- New in level 2: Lactose-free milk, about enzymes, katal and why the last bit of lactose is so slow.

### The formulas

- `EnzymeKinetics`, new in the package `kinetics`: `michaelisMenten` and `timeToConvert`, for how fast an enzyme works.

### The website

- [For teachers](https://jquanta.dev/chemistry/docs/for_teachers.html) shows which topics the exercises cover, and which ones are not there yet. What is the same for every subject moved to [For teachers and parents](https://jquanta.dev/docs/for_teachers.html).

### Uses

- JQuanta Common 0.6.1, with a fix for maps across the date line.
- The library uses JQuanta Common now too: its `Fraction` balances the reactions. The library had a `Fraction` of its own in the package `internal`, and that one is gone. If you use the formulas in your own program, Maven also downloads JQuanta Common with JFreeChart and JXMapViewer2, together about 3 MB.
- You no longer need to install Maven. `./mvnw test`, or `.\mvnw test` on Windows, gets it for you and checks that everything works.

## 0.1.0 (23 December 2026)

The first version: 10 exercises, and the formulas on Maven Central.

### The exercises

- 10 exercises: 4 in level 1 (from about 13 years old), 4 in level 2 (from about 15) and 2 in level 3 (from about 17).
- The answers and their tests are on the branch `solutions`.

### The formulas

- The library `dev.jquanta:jquanta-chemistry`, on Maven Central: the elements, formulas, reactions that balance themselves, stoichiometry, gases, solutions, thermochemistry and electrochemistry.
- Ions are read as they are written at school: `Fe3+`, `NH4+`, `SO42-` or `SO4^2-`, and complex ions such as `[Cu(H2O)6]2+`.
- It doesn't need JQuanta Common, so you can use the formulas without the charts.
- A comment on every public part in the Javadoc, with the formulas written as at school, such as pH = −log₁₀[H⁺] and c₁ · V₁ = c₂ · V₂. In the text, substances are written as H₂O and H⁺, and in code as `H2O`. A test fails when a comment is missing, so it stays complete.
- The Javadoc links to the DJUnits types, and leaves out the helpers that are only for the library itself.

### Uses

- Java 25, DJUnits 6.1.0, and JQuanta Common 0.3.0 for the charts of the exercises.
