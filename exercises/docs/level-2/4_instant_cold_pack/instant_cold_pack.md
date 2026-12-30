# Instant cold pack

**Which salt makes the best cold pack?**

![A cold pack: a bag of water and a bag of salt, with a thermometer](cold.svg)

You twist your ankle on the football field. The trainer takes a bag, squeezes it, and in seconds it is ice-cold. There was no ice in it, and no fridge near. Inside was a bag of water in a bag of white grains. When they mix, the grains dissolve, and the water gets cold.

But which grains? Table salt also dissolves in water. Does that work?

- **Level:** 2, from about 15 years old
- **Chemistry:** heat of solution, heat capacity, solubility
- **Java:** an `enum`, and methods that use each other
- **You get:** six salts with their numbers. You write the methods yourself.

**Guess first:** choose one of the six salts in the table below. Which one would you put in the pack?

## The chemistry

In a grain of salt, the ions hold on to each other. Pulling them apart takes energy. Then the water comes around them, and that gives energy back. The difference is the *heat of solution*:

- Is it above zero? Then the salt takes heat from the water.
- Is it below zero? Then it gives heat to the water.

| Salt | Formula | Heat of solution | In 100 g of water of 0 °C |
|---|---|---|---|
| ammonium nitrate | NH4NO3 | 25.69 kJ/mol | 118 g |
| urea | CO(NH2)2 | 15.33 kJ/mol | 66.7 g |
| ammonium chloride | NH4Cl | 14.78 kJ/mol | 29.4 g |
| potassium chloride | KCl | 17.22 kJ/mol | 28 g |
| table salt | NaCl | 3.88 kJ/mol | 35.7 g |
| calcium chloride | CaCl2 | −81.3 kJ/mol | 59.5 g |

The last column tells you how much can dissolve. (Urea isn't really a salt, but it does the same job.)

## Step 1: how much heat?

Our pack has 250 g of water, and it has to get 15 degrees colder. How much heat must go out of the water? Water needs 4.19 joules for each gram and each degree. First calculate it by hand, and then with the library.

Open `exercises/src/main/java/jquanta/chemistry/exercises/level2/InstantColdPack.java`. The table is in it.

<details>
<summary>Hint</summary>

`Thermochemistry.heatOfWater(water, colder)`

</details>

<details>
<summary>The answer</summary>

250 × 15 × 4.19 = 15,700 joules, or 15.7 kJ.

</details>

## Step 2: how much salt?

How many grams of each salt take that much heat? Print it for all six.

<details>
<summary>Hint</summary>

`Thermochemistry.massForHeat(heat, formula, heatOfSolution)` does it for one salt. `Salt.values()` gives you all six.

</details>

<details>
<summary>The answer</summary>

| Salt | You need |
|---|---|
| calcium chloride | 21 g |
| ammonium nitrate | 49 g |
| ammonium chloride | 57 g |
| urea | 62 g |
| potassium chloride | 68 g |
| table salt | 236 g |

Calcium chloride looks like the winner. You need only 21 grams! But wait with your order, and do step 3 first.

</details>

## Step 3: test your pack

A good engineer doesn't trust one number. Turn the question around: put 50 g of each salt in the water. How many degrees does the temperature go up or down?

<details>
<summary>Hint</summary>

1. How many moles is 50 g?
2. How much heat do they take? Multiply by the heat of solution, and keep the sign.
3. How much heat does the water need for 1 degree? Divide.

</details>

<details>
<summary>The answer</summary>

| Salt | With 50 g |
|---|---|
| ammonium nitrate | 15.3 degrees colder |
| ammonium chloride | 13.2 degrees colder |
| urea | 12.2 degrees colder |
| potassium chloride | 11.0 degrees colder |
| table salt | 3.2 degrees colder |
| **calcium chloride** | **35.0 degrees hotter** |

Look at the minus sign in the first table. Calcium chloride *gives* heat. On your ankle, that would be a nasty surprise.

In step 2, `massForHeat` only looked at how much heat, and not at which way it goes. The program was not wrong. The question was.

There are hot packs with calcium chloride, for cold hands.

</details>

## Step 4: does it dissolve?

Salt that stays on the bottom doesn't cool. Compare how much you need with how much can dissolve in 250 g of cold water. Which salts are left?

<details>
<summary>The answer</summary>

| Salt | You need | Can dissolve |
|---|---|---|
| ammonium nitrate | 49 g | 295 g |
| urea | 62 g | 167 g |
| ammonium chloride | 57 g | 74 g |
| potassium chloride | 68 g | 70 g |
| table salt | 236 g | 89 g ✗ |

Table salt can't do it. Even if you put in all the salt that dissolves, the water gets only 5.7 degrees colder.

Ammonium nitrate is the best: the least salt, and a lot of room to go colder. Real cold packs used it for years. But it makes a fire worse, and it can even explode. So now many packs have urea. Urea is number three or four in every table, but it is a lot safer. The best number doesn't always win.

</details>

## Step 5: compare with a real pack

A chemistry book gives two real packs, both with 100 mL of water:

- a cold pack with 30 g of ammonium nitrate goes down to about 0 °C
- a hot pack with 40 g of calcium chloride goes up to about 90 °C

Calculate both. The water starts at about 20 °C. Does your program agree?

<details>
<summary>The answer</summary>

23 degrees colder, so −3 °C. And 70 degrees hotter, so 90 °C. That is close to the book.

</details>

## How sure is this?

**From real sources:** the heats of solution, how much salt dissolves, and the two real packs.

**Our choice:** 250 g of water, 15 degrees and 50 g of salt.

**Left out:**

- We only cool the water. In a real pack the salt, the bag and your ankle have to get colder too. So it gets less cold than we say.
- The heats were measured with only a little salt in a lot of water. With a lot of salt they are different.
- A salt dissolves more slowly in cold water.

**Take care:** do you want to try this? Take table salt or potassium chloride (sold as low-sodium salt), a glass of water and a thermometer. Ammonium nitrate is only for a closed cold pack from the shop, or for a teacher.

## Extra challenges

- Potassium chloride only just dissolves. How cold can you make the water with each salt, if you use all that can dissolve? Does the result make sense?
- Design a *hot* pack: 200 g of water, from 10 °C to 45 °C. How much calcium chloride do you need?
- Ice takes 334 joules per gram to melt. How much ice takes the same heat as 49 g of ammonium nitrate? So why do people still use cold packs?

<details>
<summary>Some answers</summary>

- For ammonium nitrate you get 90 degrees colder, which is impossible: the water would freeze long before. A formula doesn't know when it has to stop.
- 40 g.
- 47 g of ice, so about the same. But ice needs a freezer, and a cold pack can wait for years in a bag.

</details>

Finished, or really stuck? There is a solution as well. Ask your parent or teacher: [this is where they find it](https://github.com/jquanta/jquanta-chemistry#for-parents-and-teachers).

## Where the numbers come from

- Heats of solution of the salts: V. B. Parker, US National Bureau of Standards (1965), [Thermal properties of aqueous uni-univalent electrolytes](https://nvlpubs.nist.gov/nistpubs/Legacy/NSRDS/nbsnsrds2.pdf), table 21.
- Calcium chloride, and the two real packs: LibreTexts, [Enthalpies of solution](https://chem.libretexts.org/Courses/Howard_University/General_Chemistry%3A_An_Atoms_First_Approach/Unit_4%3A__Thermochemistry/09%3A_Thermochemistry/Chapter_9.05%3A_Enthalpies_of_Solution).
- Urea: Kustov and Smirnova, Journal of Chemical & Engineering Data (2010), [data at NIST](https://trc.nist.gov/ThermoML/10.1021/je9010689.html).
- The dangers of ammonium nitrate: Wikipedia, [Ammonium nitrate](https://en.wikipedia.org/wiki/Ammonium_nitrate).
- How much dissolves: Wikipedia, [Solubility table](https://en.wikipedia.org/wiki/Solubility_table).
- Why urea takes the place of ammonium nitrate: Vernier, [An investigation of urea-containing cold packs](https://www.vernier.com/experiment/chem-i-3_an-investigation-of-urea-containing-cold-packs).

**Next:** [Lactose-free milk](../5_lactose_free_milk/lactose_free_milk.md).
