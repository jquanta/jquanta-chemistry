# What are you made of?

**Given your body weight, how many kilograms of carbon, oxygen and hydrogen are you, and how many atoms is that?**

![A person with labels for oxygen, carbon and hydrogen](body.svg)

You drink water, you breathe air, and you eat food. Almost all of that becomes you. But how much of you is oxygen, and how much is carbon? And if atoms are so small, how many of them sit in a body of 50 kg?

You are going to write a program that calculates it.

- **Level:** 1, from about 13 years old
- **Chemistry:** mass fraction, mole, Avogadro's number
- **Java:** variables, methods and `return`
- **You get:** a program that is almost finished. Only the calculations are missing.

## The chemistry: mass fraction and the mole

A mass fraction tells you which part of a mass is one substance. If 65% of your body is oxygen, then a body of 50 kg contains:

**0.65 × 50 = 32.5 kg of oxygen**

A mole is a counting unit: 6.022 × 10²³ particles. One mole of carbon atoms weighs 12.011 grams. So the number of atoms is:

**atoms = moles × Avogadro's number**

and **moles = mass ÷ molar mass**.

## DJUnits: numbers that know their unit

In normal Java, a number is just a number. `50` could be kilograms, moles or bananas. With DJUnits, a number knows what it is:

```java
Mass you = new Mass(50, Mass.Unit.kg);
```

A molar mass times an amount of substance is a mass. If you mix up a mass and a volume, Java tells you right away.

## Before you start

Is Java not on your computer yet? Then do [Getting started](https://markhm.github.io/docs/getting_started.html) first.

1. Open `exercises/src/main/java/jquanta/chemistry/exercises/level1/WhatAreYouMadeOf.java` in IntelliJ.
2. Click the green triangle next to `main` to run it.

You see this:

```
You contain null of oxygen
You contain null of carbon
You contain null of hydrogen
That is 0.0 carbon atoms
```

`null` means "nothing". The methods don't calculate anything yet. That is your job.

There is also a file with tests: `exercises/src/test/java/jquanta/chemistry/exercises/level1/WhatAreYouMadeOfTest.java`. A test checks whether your method gives the right answer. The tests are still switched off.

## Step 1: how many kilograms?

1. In `WhatAreYouMadeOfTest`, remove the line `@Disabled("Step 1: remove this line")`.
2. Run the test with the green triangle next to `testMassOf`. It turns red, because the method is not finished.
3. In `WhatAreYouMadeOf`, find the method `massOf`. Replace `return null; // TODO` with the right calculation.
4. Run the test again. Is it green? Then run `main` to see how many kilograms of oxygen you are.

The mass of one element is the body mass times the fraction.

<details>
<summary>Hint</summary>

A `Mass` can be multiplied by a number with `scaleBy`:

```java
return body.scaleBy(fraction);
```

</details>

A 50 kg person is about 32.5 kg of oxygen, 9 kg of carbon and 5 kg of hydrogen.

## Step 2: how many atoms?

Now finish `atomsIn`. Do the same as before: switch on the test, see it turn red, and make it green.

First find the moles, then multiply by Avogadro's number.

<details>
<summary>Hint</summary>

`element.molarMass().amountIn(mass)` gives the moles. `Constants.AVOGADRO` is in DJUnits.

</details>

<details>
<summary>Another hint</summary>

```java
return element.molarMass().amountIn(mass).si * Constants.AVOGADRO.si;
```

</details>

A 50 kg person has about 4.5 × 10²⁶ carbon atoms. That is a 45 with 25 zeros.

## Try to break it

What happens if you add a mass to a volume? Type this in `main`:

```java
Mass strange = you.add(new Volume(1, Volume.Unit.L));
```

IntelliJ makes it red, and the program won't start. That is the best thing about DJUnits: it finds this mistake before your program runs.

Remove the line again when you are done. You will also need `import org.djunits.quantity.Volume;` if you try it.

## Extra challenges

- How many oxygen atoms are in a 50 kg body? Oxygen is heavier than carbon, so one mole of oxygen atoms weighs more.
- Your body is not only oxygen, carbon and hydrogen. About 3% is nitrogen. How many kilograms is that?

Finished, or really stuck? There is a solution as well. Ask your parent or teacher: [this is where they find it](https://github.com/markhm/vant-hoff-chemistry#for-parents-and-teachers).

Next exercise: [Search the periodic table](../2_search_the_periodic_table/search_the_periodic_table.md)
