# The mystery white powder

**A lab tells you which elements are in a white powder. Can you always say what it is?**

![Five jars with white powder, A to E, and a question mark](powder.svg)

You find five jars with white powder in the back of a school cupboard. The labels are gone. You may not taste them, of course. So you send a bit of each to a lab, and it tells you how much of each element is in it.

Now it's your turn. What is in the jars?

- **Level:** 2, from about 15 years old
- **Chemistry:** percent by mass, formulas
- **Java:** lists, maps and a search for the best match
- **You get:** the powders and the numbers from the lab. You write the methods yourself.

**Guess first:** can two different powders have exactly the same percentages?

## The numbers from the lab

These are percentages of the mass. A dash means that the lab didn't find that element.

| Jar | H | C | O | Na | Cl | Ca |
|---|---|---|---|---|---|---|
| A | – | – | – | 39.1 | 60.9 | – |
| B | 1.1 | 14.1 | 57.2 | 27.6 | – | – |
| C | 6.8 | 39.8 | 53.4 | – | – | – |
| D | 6.4 | 42.3 | 51.3 | – | – | – |
| E | 2.8 | 25.8 | 57.8 | 13.6 | – | – |

And these are the powders that a school or a kitchen could have:

| Powder | Formula |
|---|---|
| table salt | NaCl |
| sugar | C12H22O11 |
| grape sugar | C6H12O6 |
| milk sugar | C12H22O11 |
| baking soda | NaHCO3 |
| washing soda | Na2CO3 |
| chalk | CaCO3 |
| citric acid | C6H8O7 |

## Step 1: the percentages of a powder

Open `exercises/src/main/java/jquanta/chemistry/exercises/level2/MysteryWhitePowder.java`. Both tables are in it. Write a method that gives the percentage of one element in one powder. Print them all.

<details>
<summary>Hint</summary>

`powder.formula().massFraction(element)` gives a number between 0 and 1.

</details>

<details>
<summary>The answer</summary>

| Powder | H | C | O | Na | Cl | Ca |
|---|---|---|---|---|---|---|
| table salt | – | – | – | 39.3 | 60.7 | – |
| sugar | 6.5 | 42.1 | 51.4 | – | – | – |
| grape sugar | 6.7 | 40.0 | 53.3 | – | – | – |
| milk sugar | 6.5 | 42.1 | 51.4 | – | – | – |
| baking soda | 1.2 | 14.3 | 57.1 | 27.4 | – | – |
| washing soda | – | 11.3 | 45.3 | 43.4 | – | – |
| chalk | – | 12.0 | 48.0 | – | – | 40.0 |
| citric acid | 4.2 | 37.5 | 58.3 | – | – | – |

</details>

## Step 2: the closest powder

The numbers of the lab are never exactly the same as yours. A real measurement always has a small error. So don't look for a perfect match, look for the *closest* one.

How do you say how close two rows of numbers are? Do it as on a map. For each element, take the difference and square it. Add all the squares, and take the root. Zero is a perfect match.

Write a method for that distance, and a method that finds the powder with the smallest distance. Try jars A, B and C.

<details>
<summary>The answer</summary>

| Jar | Powder | Distance |
|---|---|---|
| A | table salt | 0.3 |
| B | baking soda | 0.3 |
| C | grape sugar | 0.2 |

</details>

## Step 3: jar D

Now jar D. Your program gives one name. Is that the whole answer? Change your method so it gives a *list* of all powders that are just as close.

<details>
<summary>The answer</summary>

Sugar **and** milk sugar, both with a distance of 0.2.

They have the same formula, C12H22O11. The same atoms are there, but they are connected in another way. Chemists call these *isomers*. A lab that only counts atoms can never tell them apart, not even with a perfect machine. For your body the difference is big: many people can't digest milk sugar. The exercise [Lactose-free milk](../5_lactose_free_milk/lactose_free_milk.md) is about that.

</details>

## Step 4: jar E

And jar E? Look at the name, and also at the distance.

<details>
<summary>The answer</summary>

The program says citric acid, but the distance is 18. For the other jars it was less than 1. And citric acid has no sodium, while the lab found 13.6%. So it can't be right.

Your program always gives a name, even if the right answer is not in the list. So always look at the distance too.

Jar E is a mix: half baking soda and half citric acid. Pour water on it, and it fizzes. It is the powder in a bath bomb.

</details>

## Step 5: how good must the lab be?

A good lab is less than 0.4 wrong for each number. Would a cheaper lab be good enough?

1. Take a powder and its real percentages.
2. Add an error to each number: `error * random.nextGaussian()`. Most of these errors are smaller than `error`, and a few are bigger.
3. Let your program find the powder. Is it right?
4. Do this 2,000 times. How often is it right?

**Guess first:** which powder is the hardest to get right?

<details>
<summary>What the chart should look like</summary>

![With a bigger error, sugar goes wrong first. Table salt stays right](right_chart.png)

</details>

<details>
<summary>The answer</summary>

| Powder | Error 0.4 | Error 2 | Error 5 |
|---|---|---|---|
| table salt | 100% | 100% | 100% |
| baking soda | 100% | 100% | 97% |
| citric acid | 100% | 94% | 73% |
| sugar | 100% | 76% | 61% |
| grape sugar | 100% | 69% | 36% |

Sugar and grape sugar are the hardest, because they are so close to each other. For table salt almost any lab will do: nothing else in the list has chlorine.

So how good a lab must be depends on what you want to tell apart.

</details>

## How sure is this?

**From real sources:** chemists ask labs for numbers that are less than 0.4 wrong. That has been the rule of many science journals for years. In 2022, researchers sent the same powders to many labs, and found that even good labs often don't make it.

**Our choice:** we made up the numbers of the five jars, with small errors in them. The list of eight powders is ours as well.

**Left out:**

- Many labs don't measure oxygen. They say: what is left must be oxygen.
- Real powders are often a bit wet, or mixed with something else. Some table salt has a powder in it against lumps.
- A real chemist has more tools. Some of them also show how the atoms are connected, and those can see the difference between sugar and milk sugar.

**Take care:** never taste an unknown powder, not even a little.

## Extra challenges

- Add baking powder, starch or another white powder to the list. Does it make any of the others harder to find?
- Teach your program to say "I don't know". At which distance should it say that?
- Let your program find mixes: half of one powder and half of another. Does it find jar E?

<details>
<summary>Some answers</summary>

- Starch is C6H10O5: 6.2% H, 44.4% C and 49.3% O. That is close to sugar, so sugar gets harder.
- With a lab error of 0.4, a distance above 2 almost never happens by accident.
- Baking soda and citric acid, with a distance of 0.2.

</details>

Finished, or really stuck? There is a solution as well. Ask your parent or teacher: [this is where they find it](https://github.com/jquanta/jquanta-chemistry#for-parents-and-teachers).

## Where the numbers come from

- The rule of 0.4, and the test with many labs: Kuveke and others, ACS Central Science (2022), [An international study evaluating elemental analysis](https://pmc.ncbi.nlm.nih.gov/articles/PMC9335920).
- Molar masses: the Commission on Isotopic Abundances and Atomic Weights, [Standard atomic weights](https://ciaaw.org/atomic-weights.htm).

**Next:** [Instant cold pack](../4_instant_cold_pack/instant_cold_pack.md).
