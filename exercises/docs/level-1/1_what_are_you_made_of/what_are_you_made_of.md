# What are you made of?

**Which kind of atom do you have the most of, and how many of them are there?**

![A person with labels for oxygen, carbon and hydrogen](body.svg)

You eat, you drink and you breathe. Out of all that, your body builds itself. Most of your weight comes from only three elements: oxygen, carbon and hydrogen. The picture shows how your weight is shared between them.

But weight is not the same as number. A bag of 1 kg can hold a few potatoes, or thousands of grains of rice. So which kind of atom do you have the most of?

- **Level:** 1, from about 13 years old
- **Chemistry:** elements, the mole, Avogadro's number
- **Java:** variables, methods and `return`
- **You get:** a program that is almost finished. Only the calculations are missing.

**Guess first:** oxygen, carbon or hydrogen? Look at the picture, choose one, and write it down.

## The chemistry: counting atoms with a scale

Atoms are too small to count one by one. So chemists weigh them. A bank does the same: it weighs a bag of coins, and then it knows how many coins there are.

For that, you need two numbers:

- **A mole** is a number of things, just like a dozen is 12 things. But a mole is a lot more: 602,214,076,000,000,000,000,000. That is *Avogadro's number*, and we write it as 6.022 × 10²³.
- **The molar mass** tells you how much one mole of atoms weighs. It is different for each element: 1 gram for hydrogen, 12 grams for carbon and 16 grams for oxygen.

So 12 grams of carbon is 1 mole, and 24 grams of carbon is 2 moles.

## DJUnits: numbers that know their unit

In normal Java, a number is just a number. `50` could be kilograms, liters or bananas. We use DJUnits, and there a number knows what it is:

```java
Mass you = new Mass(50, Mass.Unit.kg);
```

## Before you start

Is Java not on your computer yet? Then do [Getting started](https://jquanta.dev/docs/getting_started.html) first.

1. Open `exercises/src/main/java/jquanta/chemistry/exercises/level1/WhatAreYouMadeOf.java` in IntelliJ.
2. Click the green triangle next to `main` to run it.

It starts like this:

```
Oxygen: null
Carbon: null
Hydrogen: null
Oxygen atoms: 0.0
```

`null` means "nothing". The methods don't calculate anything yet. That is your job.

There is also a file with tests: `exercises/src/test/java/jquanta/chemistry/exercises/level1/WhatAreYouMadeOfTest.java`. A test checks if your method gives the right answer. The tests are still switched off.

## Step 1: how many kilograms?

The program is about somebody of 50 kg. Do you want to use another weight? Change it in `main`.

1. In `WhatAreYouMadeOfTest`, remove the line `@Disabled("Step 1: remove this line")`.
2. Run the test with the green triangle next to `testMassOf`. It turns red, because the method is not finished.
3. In `WhatAreYouMadeOf`, find the method `massOf`. Replace `return null; // TODO` with the right calculation.
4. Run the test again. Is it green? Then run `main`.

`part` is a number between 0 and 1. For oxygen it is 0.65, because 65% of your weight is oxygen.

<details>
<summary>Hint</summary>

You can't write `body * part`, because `body` is not a plain number. Use `scaleBy`:

```java
return body.scaleBy(part);
```

</details>

<details>
<summary>The answer</summary>

32.5 kg of oxygen, 9 kg of carbon and 5 kg of hydrogen. Oxygen is the heaviest part of you by far.

</details>

## Step 2: how many atoms?

Now finish `atomsIn`. Do the same as before: switch on the test, see it turn red, and make it green.

First find out how many moles it is. Then multiply by Avogadro's number.

<details>
<summary>Hint</summary>

The element knows its own molar mass, and Avogadro's number is in DJUnits. The `.si` at the end makes it a plain number.

```java
double moles = element.molarMass().amountIn(mass).si;
```

```java
Constants.AVOGADRO.si
```

</details>

<details>
<summary>The answer</summary>

| | Weight | Atoms |
|---|---|---|
| Oxygen | 32.5 kg | 1.2 × 10²⁷ |
| Carbon | 9 kg | 0.45 × 10²⁷ |
| Hydrogen | 5 kg | 3.0 × 10²⁷ |

Java writes 3.0 × 10²⁷ as `3.0E27`. That is a 3 with 27 zeros.

You have more hydrogen atoms than all the other atoms together! Hydrogen is only 10% of your weight, but a hydrogen atom is 16 times as light as an oxygen atom. So it takes a lot of them.

How big is that number? Scientists think there are between 10²² and 10²⁴ stars in the universe. You have at least a thousand times as many hydrogen atoms.

</details>

## Step 3: take out the water

About 60% of your weight is water. Water is H2O, so it is made of hydrogen and oxygen. What is left if you take out all the water? **Guess:** which element is the heaviest part of a dry you?

Finish `withoutWater`. Work it out like this:

1. How heavy is all the water in the body?
2. How much of this element is in that water?
3. Subtract that from what you found in step 1.

<details>
<summary>Hint</summary>

The library knows which part of the weight of water is hydrogen, and which part is oxygen:

```java
Compound.WATER.formula().massFraction(element)
```

For carbon this gives 0, because there is no carbon in water. You can subtract with `mass.subtract(otherMass)`.

</details>

<details>
<summary>The answer</summary>

| | With water | Without water |
|---|---|---|
| Oxygen | 32.5 kg | 5.9 kg |
| Carbon | 9 kg | 9 kg |
| Hydrogen | 5 kg | 1.6 kg |

Now carbon is the heaviest. That is true for all living things: they are built with carbon, and filled with water. Wood, bread, cotton and hair are full of carbon too. It is why they turn black when they burn.

So there are three good answers to "what are you made of?": oxygen if you weigh, hydrogen if you count, and carbon if you look at what the water leaves behind.

</details>

## Try to break it

What happens if you add a volume to a mass? Type this in `main`:

```java
Mass strange = you.add(new Volume(1, Volume.Unit.L));
```

IntelliJ makes it red, and the program won't start. A kilogram plus a liter means nothing, and Java knows it. So this mistake is found before your program even runs.

Remove the line again when you are done.

## How sure is this?

**From real sources:** the parts of oxygen, carbon and hydrogen, the molar masses, Avogadro's number and the number of stars.

**Our choice:** a person of 50 kg, and 60% water.

**Left out:**

- Every body is different. Muscle has a lot of water, and fat has only a little. So 50% to 65% water is all normal, and then the other numbers change too.
- The last 7% of your weight is nitrogen, calcium, phosphorus and a little of many other elements.

The number of atoms can be 10% wrong. But the winner stays the same.

## Extra challenges

- Calculate the number of atoms in a *dry* you. Does carbon win now?
- About 3% of your weight is nitrogen, and 1.5% is calcium. How many kilograms is that? And how many atoms?
- Your body has about 4 grams of iron. How many atoms is that?

<details>
<summary>Some answers</summary>

- No, hydrogen still wins: about 9.8 × 10²⁶ atoms of hydrogen, and 4.5 × 10²⁶ of carbon.
- 1.5 kg of nitrogen, with 6.4 × 10²⁵ atoms. 0.75 kg of calcium, with 1.1 × 10²⁵ atoms.
- 4.3 × 10²² atoms. Even in those 4 grams there may be more atoms than there are stars.

</details>

Finished, or really stuck? There is a solution as well. Ask your parent or teacher: [this is where they find it](https://github.com/jquanta/jquanta-chemistry#for-parents-and-teachers).

## Where the numbers come from

- The elements and the water in a body: Wikipedia, [Composition of the human body](https://en.wikipedia.org/wiki/Composition_of_the_human_body).
- The number of stars: European Space Agency, [How many stars are there in the Universe?](https://www.esa.int/Science_Exploration/Space_Science/Herschel/How_many_stars_are_there_in_the_Universe)
- Molar masses: the Commission on Isotopic Abundances and Atomic Weights, [Standard atomic weights](https://ciaaw.org/atomic-weights.htm).

**Next:** [Search the periodic table](../2_search_the_periodic_table/search_the_periodic_table.md).
