# Lactose-free milk

**How much lactase makes a liter of milk lactose-free, and why is the last bit of lactose so slow?**

![A liter of milk. The enzyme lactase cuts each lactose molecule into glucose and galactose](lactase.svg)

Milk has a sugar of its own: lactose. Many people cannot digest it well. Lactose-free milk is normal milk with an enzyme added: lactase. Lactase cuts every lactose molecule into two smaller sugars, glucose and galactose. A dairy puts the lactase in a cold tank of milk and waits. How much lactase does a liter need, and how long does it take?

- **Level:** 2, from about 15 years old
- **Chemistry:** enzymes as catalysts, catalytic activity in katal, Michaelis-Menten
- **Java:** loops of small time steps, a search, and SimpleChart
- **You get:** an empty file. You design the program yourself.

**Take care:** do not drink milk that has stood at room temperature for hours. Microbes grow in it.

**Guess first:** the lactase splits half of the lactose in about 14 hours. How long does it take to split the other half? Another 14 hours, less, or more?

## The chemistry

Lactose is C12H22O11, the same atoms as table sugar, in another order. With a water molecule, lactase cuts it into glucose and galactose. Both of those are C6H12O6:

**C12H22O11 + H2O → glucose + galactose**

An enzyme is a catalyst: it makes a reaction go faster, and it is not used up. How fast it works is its *catalytic activity*. The unit is the katal: 1 kat splits 1 mole per second. That is a huge amount, so we use the microkatal: 1 µkat = 1 µmol per second. In Java this is a `CatalyticActivity`, and the units work like this:

- `AmountOfSubstance` divided by `Duration` gives a `CatalyticActivity`.
- `CatalyticActivity` times `Duration` gives an `AmountOfSubstance`.

An enzyme only works at full speed when there is a lot of lactose around it. When the lactose runs out, the enzyme waits longer and longer for the next molecule. Leonor Michaelis and Maud Menten described this in 1913:

**speed = full speed × [S] / (Km + [S])**

[S] is the concentration of lactose. Km is the *Michaelis constant*: at that concentration, the enzyme works at half speed. For the lactase of the yeast *Kluyveromyces lactis*, the one dairies use, Km is 12 to 17 mmol/L. We use 15 mmol/L. `EnzymeKinetics.michaelisMenten` does this formula for you.

| Milk | Value |
| --- | --- |
| Density | 1.03 kg per liter |
| Lactose | 4.8% of the mass |
| Lactose-free | less than 0.01% lactose |
| Lactose-reduced | less than 1% lactose |

## Step 1: how much lactose?

How many grams of lactose are in 1 liter of milk? And how many moles?

<details>
<summary>Hint</summary>

The chemistry library finds the molar mass from the formula. A density times a volume gives a mass.

```java
Formula lactose = Formula.of("C12H22O11");
Mass milk = new Density(1.03, Density.Unit.g_cm3).multiply(liter);
Mass sugar = milk.scaleBy(0.048);
AmountOfSubstance n = lactose.molarMass().amountIn(sugar);
```

</details>

<details>
<summary>The answer</summary>

The liter weighs 1030 g, so it has 49.4 g of lactose. Lactose is 342.30 g/mol, so that is 0.144 mol.

</details>

## Step 2: how much may be left?

Lactose-free milk has less than 0.01% lactose. How many grams and millimoles may be left in the liter? Which part of the lactose must the lactase split?

<details>
<summary>The answer</summary>

At most 0.103 g, or 0.30 mmol. The lactase must split 99.79% of the lactose.

</details>

## Step 3: at full speed

In a dairy the milk stays in the cold tank for 24 hours. Say the lactase always worked at full speed. How much activity does it need to split the lactose in 24 hours? Give it in µkat, and in µmol per minute.

<details>
<summary>Hint</summary>

Divide the lactose that must be split by the time:

```java
Duration day = new Duration(24, Duration.Unit.h);
CatalyticActivity fullSpeed = toSplit.divide(day);
```

</details>

<details>
<summary>The answer</summary>

1.67 µkat. That is 100 µmol of lactose per minute.

</details>

## Step 4: slower near the end

Now use Michaelis-Menten. Start with all the lactose and a full speed of 1.67 µkat. Every minute, find the speed, and take away what the lactase splits in that minute. When is half of the lactose split? When is the milk lactose-free? How much is left after 24 hours?

<details>
<summary>Hint</summary>

One minute in your loop:

```java
Concentration c = Concentration.of(left, liter);
CatalyticActivity speed =
        EnzymeKinetics.michaelisMenten(fullSpeed, c, km);
left = left.subtract(speed.multiply(minute));
```

with `km = Concentration.ofMolesPerLiter(0.015)`. Count the minutes until `left` is no more than what step 2 allows.

</details>

<details>
<summary>The answer</summary>

Half is split after 13.8 h. Lactose-free takes 39.4 h, so the second half takes another 25.6 h, almost twice as long as the first half. After 24 hours, 8.9 g of lactose is still left.

At the start, the milk has 144 mmol/L of lactose, much more than Km, so the lactase works at 91% of full speed. At the end, there is only 0.3 mmol/L, and the lactase works at 2% of full speed.

</details>

## Step 5: enough for 24 hours

How much activity makes the liter lactose-free in 24 hours, with Michaelis-Menten? Start at 1.67 µkat, and add 0.01 µkat until it is fast enough. Then draw the lactose left against the time with [`SimpleChart`](../../drawing_a_chart.md), from 0 to 48 hours: once at full speed all the time, and twice with Michaelis-Menten (1.67 µkat, and your answer).

<details>
<summary>Hint</summary>

Put step 4 in a method that gives the time for an activity. Then:

```java
while (timeUntil(activity).gt(day)) {
    activity = activity.add(aBitMore);
}
```

For the chart, use `chart.setXAxis("Time", Duration.Unit.h)` and add a point every 15 minutes. A lot of points makes the chart slow.

</details>

<details>
<summary>The answer</summary>

2.74 µkat, 1.64 times as much as at full speed.

</details>

<details>
<summary>What the chart should look like</summary>

![Lactose left in 1 liter against the time, for three cases](lactose_chart.png)

At full speed all the time, the line goes straight down and hits zero at 24 hours. With Michaelis-Menten the lines bend: they creep towards zero at the end.

</details>

## Step 6: fridge or room temperature?

A study at a dairy in Germany made lactose-free milk in two ways, with the same lactase C:

| | In the tank | In the closed pack |
| --- | --- | --- |
| Temperature | 5 °C | 20 °C |
| Time | 24 hours | 72 hours |
| Lactase per liter | 9120 U | 780 U |
| Lactose left | less than 0.008% | less than 0.008% |

U is the seller's own unit of activity. We could not find one definition of it that we trust, so we do not turn it into katal. But you do not need to: compare the two with each other. Twice the enzyme does the same work in half the time. So "units times hours" tells you how much work the lactase had to do. How many times as fast does it work at 20 °C as at 5 °C?

<details>
<summary>Hint</summary>

First check that twice the enzyme takes half the time: take twice your answer of step 5. Then compare 9120 U × 24 h with 780 U × 72 h.

</details>

<details>
<summary>The answer</summary>

Twice 2.74 µkat is 5.48 µkat, and that makes the milk lactose-free in 12.0 h: exactly half the time.

9120 × 24 = 218,880 and 780 × 72 = 56,160. So at 20 °C the lactase works 3.9 times as fast as at 5 °C.

Why do dairies use the cold tank, then? Milk has microbes before it is heated, and they grow faster when it is warmer. In the closed pack, the milk was already heated to make it sterile, so it can stand at 20 °C.

</details>

## How sure is this?

**From real sources:** the density of milk (1.028 to 1.038 kg/L), 4.8% lactose (it can be 3.6% to 5.5%), the limits for lactose-free (0.01%) and lactose-reduced (1%) in many countries, the formula and molar mass of lactose, Km of 12 to 17 mmol/L, and the study: 24 hours at 5 °C with 9120 U, and 72 hours at 20 °C with 780 U.

**Our choice:** a density of 1.03 kg/L, Km = 15 mmol/L, steps of 1 minute, and 0.01 µkat steps in the search. In step 6 we say that both doses in the study were just enough. The study used the amounts the seller recommends, so they may have been a bit more than enough.

**Left out:**

- Galactose, one of the two new sugars, gets in the way of the lactase and slows it down. We left that out. With it, the end goes even slower.
- Km was measured in a lab, not in cold milk. In cold milk it may be different.
- Lactase also glues some sugars together into new, longer sugars, instead of only cutting.
- An enzyme slowly loses its activity. We say it stays the same.

So the numbers show how it works, but a dairy measures the lactose at the end, and does not trust a calculation.

## Extra challenges

- **Lactose-reduced:** how long does 1.67 µkat take to make the milk lactose-reduced (less than 1%)?
- **Sweeter and heavier:** how many grams of glucose and galactose does the lactose of 1 liter become? Why is that more than 49.4 g? Lactose-free milk tastes sweeter. Use this table (table sugar = 1) to explain why.

  | Sugar | How sweet |
  | --- | --- |
  | Lactose | 0.2 to 0.4 |
  | Galactose | 0.5 to 0.7 |
  | Glucose | 0.6 to 0.7 |

- **Another lactase:** another lab measured a Km of 80 mmol/L for a lactase from the same yeast, in whey at 45 °C. How long does 2.74 µkat take then? How much do you need for 24 hours?
- **The label:** often 1 U means 1 µmol per minute. If the 9120 U of the study were that, how many µkat would it be? How many times what you found in step 5? Why could the seller's unit be so different?
- **Van 't Hoff's rule:** many reactions in living things go 2 to 3 times as fast for every 10 degrees warmer. From 5 °C to 20 °C is one and a half times 10 degrees. How many times as fast per 10 degrees is the lactase of step 6? Use `Temperature` and `TemperatureDifference`.

<details>
<summary>Some answers</summary>

- **Lactose-reduced:** 23.0 h, even less than 24 hours. Most of the slow end is not needed.
- **Sweeter and heavier:** 52.0 g, 26.0 g of each. Water joins in the reaction: 2.6 g of it. Glucose and galactose taste a lot sweeter than lactose, so the milk tastes sweeter with the same amount of sugar.
- **Another lactase:** 65 h, and 7.39 µkat for 24 hours. Km matters a lot.
- **The label:** 152 µkat, 56 times what the model needs. The seller measures with its own method: maybe another substance than lactose, another temperature and another acidity. Then the number means something else. That is why we did not use it.
- **Van 't Hoff's rule:** 3.9 to the power 10/15 is 2.5. That fits the rule.

</details>

Finished, or really stuck? There is a solution as well. Ask your parent or teacher: [this is where they find it](https://github.com/jquanta/jquanta-chemistry#for-parents-and-teachers).

## Where the numbers come from

- Density of milk, lactose 4.8% (3.6% to 5.5%): Tetra Pak, [Dairy Processing Handbook, The chemistry of milk](https://dairyprocessinghandbook.tetrapak.com/chapter/chemistry-milk).
- Lactose-free less than 0.01%, lactose-reduced less than 1%, lactase makes glucose and galactose, the sweetness table, microbes at higher temperatures: Tetra Pak, [Dairy Processing Handbook, Lactose-free dairy products](https://dairyprocessinghandbook.tetrapak.com/chapter/lactose-free-dairy-products).
- Lactose, C12H22O11, 342.30 g/mol: [NIST Chemistry WebBook](https://webbook.nist.gov/cgi/cbook.cgi?ID=C63423).
- Km of 12 to 17 mmol/L for lactose, and lactase making longer sugars: Dickson, Dickson and Markin (1979), [Purification and properties of an inducible β-galactosidase isolated from the yeast Kluyveromyces lactis](https://doi.org/10.1128/jb.137.1.51-61.1979), Journal of Bacteriology 137.
- The dairy study (5 °C for 24 hours with 9120 U, 20 °C for 72 hours with 780 U, less than 0.008% left): Knudsen and others (2024), [Impact of hydrolysis method and lactase preparation on proteolysis and glycation in long-term stored lactose-hydrolysed UHT milk](https://doi.org/10.1016/j.idairyj.2024.105946), International Dairy Journal 154.
- Km of 80 mmol/L in whey, and galactose slowing the lactase: Beltran and Acosta (2012), [Hechos Microbiológicos 3(2)](https://revistas.udea.edu.co/index.php/hm/article/download/18734/16053/65866).
- The katal and the enzyme unit (1 U = 1 µmol per minute = 16.67 nkat): Wikipedia, [Katal](https://en.wikipedia.org/wiki/Katal) and [Enzyme unit](https://en.wikipedia.org/wiki/Enzyme_unit).
- Michaelis and Menten, 1913: Wikipedia, [Michaelis-Menten kinetics](https://en.wikipedia.org/wiki/Michaelis%E2%80%93Menten_kinetics).
- 2 to 3 times as fast per 10 degrees: Wikipedia, [Q10 (temperature coefficient)](https://en.wikipedia.org/wiki/Q10_(temperature_coefficient)).

**Next:** [Breathing on Mars](../../level-3/1_breathing_on_mars/breathing_on_mars.md).
