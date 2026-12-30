# Drop by drop

**You add a base to an acid, drop by drop. How does the pH change?**

![Two dots in an empty chart: pH 1 at the start, and pH 7 after 25 mL. What happens between them?](titration.svg)

You have a glass with 25 mL of acid. You also have a base, and it is just as strong. A base takes acid away. So after 25 mL of base, all the acid is gone.

At the start the pH is 1. After 25 mL it is 7, just like pure water. But how does it go from 1 to 7, and what happens if you go on?

- **Level:** 2, from about 15 years old
- **Chemistry:** acids and bases, pH, titration
- **Java:** a `while` loop, charts
- **You get:** the numbers of the acid and the base. You write the methods yourself.

**Guess first:** draw it on paper. Put the two dots from the picture in a chart, and draw your line through them, up to 50 mL. Keep the paper.

## The chemistry

An acid gives hydrogen ions, H⁺. A base takes them, and makes water. The more H⁺ there is in a liter, the more acidic it is.

That number can be very small. Pure water has 0.0000001 mol/L. Nobody likes to count those zeros, so chemists let the pH count for them:

| H⁺ in a liter | pH |
|---|---|
| 0.1 mol | 1 |
| 0.01 mol | 2 |
| 0.001 mol | 3 |
| 0.0000001 mol | 7 |

Look closely at this table. From pH 1 to pH 2, how much of the acid is gone?

Adding a base bit by bit, and measuring all the time, is called a *titration*.

## Step 1: a few numbers

Open `exercises/src/main/java/jquanta/chemistry/exercises/level2/DropByDrop.java`. Write a method that gives the pH after some base. The library does the chemistry:

```java
Solutions.titrationPh(ACID, ACID_VOLUME, BASE, added)
```

Print the pH after 0, 10, 20, 24, 25, 26, 30 and 50 mL. Do you already see something strange?

<details>
<summary>The answer</summary>

| Base | pH |
|---|---|
| 0 mL | 1.00 |
| 10 mL | 1.37 |
| 20 mL | 1.95 |
| 24 mL | 2.69 |
| 25 mL | 7.00 |
| 26 mL | 11.29 |
| 30 mL | 11.96 |
| 50 mL | 12.52 |

20 mL of base does almost nothing. Then 2 mL more takes you from pH 2.7 to 11.3.

</details>

## Step 2: draw it

Calculate the pH for every 0.1 mL from 0 to 50, and draw the line with [`SimpleChart`](../../drawing_a_chart.md). Put your paper next to it.

<details>
<summary>What the chart should look like</summary>

![The pH stays low, jumps up at 25 mL, and then stays high](ph_chart.png)

</details>

## Step 3: why does it jump?

Something strange happens at 25 mL. But the base is not stronger there, and each drop is the same. So why does the pH jump?

Let the program find out. Write a method that adds base until the pH is 2. Do the same for pH 3 and pH 4. How much *extra* base does each step take?

<details>
<summary>Hint</summary>

Start at 0 mL. As long as the pH is too low, add 0.01 mL and look again. That is a `while` loop.

</details>

<details>
<summary>The answer</summary>

| To | Base | Extra |
|---|---|---|
| pH 2 | 20.46 mL | 20.46 mL |
| pH 3 | 24.51 mL | 4.05 mL |
| pH 4 | 24.96 mL | 0.45 mL |

Each step takes about ten times less! To go up by 1, you have to take away nine tenths of the acid that is left. At the start, that is a lot. Close to the end there is almost nothing left, so nine tenths of it is almost nothing too.

One drop is about 0.05 mL. At 24.95 mL the pH is 4. One drop later it is 7, and after one more drop it is 10. Now you know why people do this drop by drop.

</details>

## Step 4: look at the acid itself

So is there really a jump in the glass? Draw one more chart, but now with the H⁺ in mol/L and not with the pH.

<details>
<summary>Hint</summary>

```java
phAfter(added).hydrogenIonConcentration().molesPerLiter()
```

</details>

<details>
<summary>What the chart should look like</summary>

![The acid goes down in a smooth curve, and is zero after 25 mL](acid_chart.png)

There is no jump. The acid slowly runs out, just as you would think. The jump comes from the pH, because pH counts zeros. It makes very small numbers look big.

</details>

## Step 5: use the jump

The jump is very useful. It tells you exactly when the acid is gone. That is how a lab measures how strong an unknown acid is.

You have 25 mL of an acid, and you don't know how strong it is. The jump comes after 17.3 mL of your base. How many mol/L is the acid?

<details>
<summary>Hint</summary>

At the jump, there were just as many moles of base as of acid. `BASE.multiply(volume)` gives the moles, and `Concentration.of(moles, volume)` gives the mol/L.

</details>

<details>
<summary>The answer</summary>

0.0692 mol/L. In a real lab you add a few drops of a dye that changes color between acid and base. In the jump, one drop is enough to change the color.

</details>

## How sure is this?

**From real sources:** how a titration of a strong acid with a strong base goes, and the size of a drop.

**Our choice:** 25 mL of acid and 0.10 mol/L for both. These are normal numbers for a school lab.

**Left out:**

- This is for a *strong* acid, such as hydrochloric acid. It gives away all its H⁺ at once. Vinegar is a weak acid, and its line starts higher and has a smaller jump.
- Pure water has pH 7 at 25 °C. In hot water it is a bit lower.
- With a lot of acid in the water, the ions get in each other's way. Then a real pH meter shows something like 1.1, and not 1.0.

**Take care:** strong acids and bases burn your skin and your eyes. A real titration is for a school lab, with safety glasses.

## Extra challenges

- What if the base is twice as strong? Where is the jump then? And is it a bigger jump?
- You start with acid that is 100 times weaker, and the base is 100 times weaker too. What happens to the jump?
- Orange juice has a pH of about 3.5, and the acid in your stomach about 1.5. How many times as much H⁺ is there in your stomach?

<details>
<summary>Some answers</summary>

- After 12.5 mL. It is only a tiny bit bigger.
- It is still at 25 mL, but it is a lot smaller: the pH starts at 3, and doesn't get above 11.
- 100 times as much. Two steps of pH is 10 × 10.

</details>

Finished, or really stuck? There is a solution as well. Ask your parent or teacher: [this is where they find it](https://github.com/jquanta/jquanta-chemistry#for-parents-and-teachers).

## Where the numbers come from

- What a titration looks like, with strong and weak acids: Wikipedia, [Titration curve](https://en.wikipedia.org/wiki/Titration_curve).
- What pH means, and the pH of juice and stomach acid: Wikipedia, [pH](https://en.wikipedia.org/wiki/PH).
- The size of a drop: Wikipedia, [Drop (unit)](https://en.wikipedia.org/wiki/Drop_(unit)).

**Next:** [The mystery white powder](../3_mystery_white_powder/mystery_white_powder.md).
