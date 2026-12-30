# Inflate a balloon with baking soda

**You use twice as much baking soda. Do you get twice as much gas in the balloon?**

![A bottle with vinegar and baking soda, and a balloon on top](balloon.svg)

Pour vinegar on baking soda, and it foams. The bubbles are carbon dioxide. Put a balloon on the bottle, and the gas blows it up. You don't even have to use your lungs.

How much do you need for a balloon of 1 liter? And what if you want a bigger one?

- **Level:** 1, from about 13 years old
- **Chemistry:** the limiting reagent, a gas law
- **Java:** combining formulas, `if`
- **You get:** a program with empty methods, and a chart that waits for them.

**Guess first:** you have 50 mL of vinegar in the bottle. You add 2 grams of baking soda, then you do it again with 4 grams, and then with 8 grams. What happens to the balloon each time?

## The chemistry

Baking soda and vinegar make salt, water and carbon dioxide:

**NaHCO3 + CH3COOH → CH3COONa + H2O + CO2**

Look at the numbers in front of the formulas. There are none, so they are all 1. **One** NaHCO3 and **one** CH3COOH make **one** CO2.

It is like making a sandwich with one slice of cheese and one slice of ham. You have 10 slices of cheese and 4 slices of ham. How many sandwiches can you make? Keep that number in mind for step 3.

## Before you start

1. Open `exercises/src/main/java/jquanta/chemistry/exercises/level1/BakingSodaBalloon.java`.
2. Run it. All answers are still `null`.

There is a test file as well: `BakingSodaBalloonTest.java`. Switch a test on when you start a step.

## Step 1: how much gas is in the balloon?

A mole of gas always takes the same room, whatever gas it is. In a room of 20 °C that is about 24 liters. So how many moles are in 1 liter? Finish `gasIn`.

<details>
<summary>Hint</summary>

The library has the gas law. It needs the pressure, the volume and the temperature:

```java
return GasLaws.amount(AIR, balloon, ROOM);
```

</details>

<details>
<summary>The answer</summary>

0.0416 mol, which is 1 ÷ 24.

</details>

## Step 2: what do you need?

One CO2 needs one NaHCO3 and one CH3COOH. So you need just as many moles of both as you found in step 1. Finish `sodaFor` and `vinegarFor`.

<details>
<summary>Hint for the baking soda</summary>

The molar mass makes a mass out of moles:

```java
Compound.BAKING_SODA.molarMass().multiply(moles)
```

</details>

<details>
<summary>Hint for the vinegar</summary>

Vinegar is mostly water. `VINEGAR` says how many moles of acid there are in a liter: 0.83. This finds how much vinegar has the moles that you need:

```java
VINEGAR.volumeFor(moles)
```

</details>

<details>
<summary>The answer</summary>

3.5 grams of baking soda, and 50 mL of vinegar. That is less than a teaspoon, and one small coffee cup.

</details>

## Step 3: more and more baking soda

Now turn the question around: you know what goes into the bottle. How big does the balloon get? Finish `balloonFrom`. Think of the sandwiches: which of the two runs out first?

<details>
<summary>Hint</summary>

1. How many moles of baking soda are there? Use `molarMass().amountIn(soda)`.
2. How many moles of acid are there? That is `VINEGAR.multiply(vinegar)`.
3. Take the smallest one. You can compare them with `lt`, *less than*.
4. `GasLaws.volume(gas, AIR, ROOM)` gives the volume.

</details>

Then add `chart().show();` to `main`. It uses your method, with 50 mL of vinegar and more and more baking soda.

<details>
<summary>What the chart should look like</summary>

![The size of the balloon against the baking soda: a line that goes up and is flat after 3.5 grams](balloon_chart.png)

</details>

<details>
<summary>The answer</summary>

| Baking soda | Balloon |
|---|---|
| 1 g | 286 mL |
| 2 g | 573 mL |
| 3 g | 859 mL |
| 4 g | 998 mL |
| 10 g | 998 mL |

First, twice as much baking soda gives twice as much gas. But after 3.5 grams, nothing changes any more. The vinegar is finished, and the rest of the baking soda just stays on the bottom.

What runs out first is called the *limiting reagent*. With 10 slices of cheese and 4 slices of ham, it is the ham: you make 4 sandwiches.

</details>

## Step 4: try it for real

You need baking soda, vinegar, a small bottle, a few balloons, a kitchen scale and a string.

1. Put 50 mL of vinegar in the bottle.
2. Put the baking soda in the balloon. A funnel of paper helps.
3. Pull the balloon over the bottle, and then lift it up, so the baking soda falls in.
4. Wait until the foam is gone. Measure around the balloon with the string.

Do it with 1, 2, 4 and 8 grams. A round balloon of 1 liter is about 39 cm around.

**Take care:** never close the bottle with a cap, because the gas needs room. Nobody drinks what is in the bottle.

<details>
<summary>What you may see</summary>

The balloon gets bigger from 1 to 4 grams, and with 8 grams it is not bigger than with 4. The balloon is a bit smaller than the program says. Under [How sure is this?](#how-sure-is-this) you can read why.

Let go of the balloon: it falls faster than a balloon that you fill with a pump. Carbon dioxide is heavier than air.

</details>

## How sure is this?

**From real sources:** vinegar with 5% acid, which is 0.83 mol in a liter, and how much carbon dioxide dissolves in water.

**Our choice:** a room of 20 °C and the normal pressure of the air.

**Left out:**

- Some gas stays in the vinegar, just like in a soft drink. That can be up to 4% of a liter of gas.
- The rubber squeezes the gas a little, so it takes less room.
- Some gas gets away before the balloon is on the bottle.

All three make the real balloon smaller. Also look at the bottle of vinegar: some have 4% acid, and others 8%.

## Extra challenges

- You have only 20 mL of vinegar, and lots of baking soda. How big does the balloon get?
- You want to use all of 10 grams of baking soda. How much vinegar do you need? How big is the balloon then?
- Twice as much gas doesn't make the balloon twice as *wide*. How far around is it with 1, 2 and 4 grams, if it is a perfect ball?

<details>
<summary>Some answers</summary>

- 399 mL. The vinegar runs out first.
- 143 mL of vinegar, and 2.9 liters of gas.
- 26 cm, 32 cm and 39 cm. The balloon grows in three directions at the same time.

</details>

Finished, or really stuck? There is a solution as well. Ask your parent or teacher: [this is where they find it](https://github.com/jquanta/jquanta-chemistry#for-parents-and-teachers).

## Where the numbers come from

- How much acid is in vinegar: Wikipedia, [Vinegar](https://en.wikipedia.org/wiki/Vinegar).
- How much carbon dioxide dissolves in water, 1.45 grams in a liter at 25 °C: Wikipedia, [Carbon dioxide](https://en.wikipedia.org/wiki/Carbon_dioxide).

**Next:** [The better lemon battery](../../level-2/1_the_better_lemon_battery/the_better_lemon_battery.md).
