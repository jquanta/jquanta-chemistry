# Descaling the kettle

**How often must you clean your kettle, and what is the best way to do it?**

![A kettle with limescale and a bottle of vinegar](kettle.svg)

Look into an old kettle. In many places there is a hard white crust on the bottom: *limescale*. Nobody put it there. It came out of the tap, and you drank the rest.

How long does it take before there is too much of it? And what works best against it: vinegar, or the citric acid from a lemon?

- **Level:** 3, from about 17 years old
- **Chemistry:** hard water, carbonates and acids, gas volume, solubility
- **Java:** design the whole program
- **You get:** an empty file, `exercises/src/main/java/jquanta/chemistry/exercises/level3/DescalingTheKettle.java`. You design the program yourself.

**Guess first:** you boil 2 liters a day. When is there 5 grams of limescale in the kettle, a full teaspoon? After a week, two weeks or a year? And is that the same in Amsterdam and in London?

## The numbers

| | |
|---|---|
| Hardness of the water in Amsterdam | 1.40 mmol/L |
| Hardness of the water in London | 2.75 mmol/L |
| You boil | 2 liters a day |
| Too much limescale | 5 g |
| Vinegar | 0.83 mol/L of acetic acid, CH3COOH |
| Citric acid | C6H8O7, a white powder |
| Calcium citrate | 0.95 g dissolves in 1 liter |

1 mmol is a thousandth of a mole. *Hardness* tells you how much calcium is in the water. Rain takes it out of chalk and limestone on its way through the ground.

## Step 1: where does it come from?

In cold water, the calcium is dissolved. You can't see it. But when the water gets hot, this happens:

**Ca(HCO3)2 → CaCO3 + H2O + CO2**

The CaCO3 can't stay in the water. It is chalk, and it sticks to the kettle.

How many grams of CaCO3 can 1 liter of water leave, in Amsterdam and in London?

<details>
<summary>The answer</summary>

0.140 g in Amsterdam, and 0.275 g in London. London stands on thick layers of chalk.

</details>

## Step 2: how often must you clean?

After how many days is there 5 grams in each kettle? Make a chart for 60 days. When there is too much, you clean the kettle, and it starts again at zero.

<details>
<summary>What the chart should look like</summary>

![Two saw blades: the kettle in London is full of limescale almost twice as often](kettle_chart.png)

</details>

<details>
<summary>The answer</summary>

After 18 days in Amsterdam, and after 10 days in London. That is about the most it can be. In a real kettle, part of the chalk goes into your tea.

In a year this adds up to 102 grams in Amsterdam, and 201 grams in London.

</details>

## Step 3: vinegar

An acid makes the chalk dissolve, and you see bubbles:

**CaCO3 + CH3COOH → Ca(CH3COO)2 + H2O + CO2**

1. Balance the reaction.
2. How many milliliters of vinegar do you need for 5 g?
3. How many liters of gas come out, at 20 °C and 1 atmosphere?

<details>
<summary>The answer</summary>

1. CaCO3 + **2** CH3COOH → Ca(CH3COO)2 + H2O + CO2
2. 120 mL, a small glass.
3. 1.20 liters. That is why it foams so much!

What is left, calcium acetate, dissolves well. You pour it down the sink.

</details>

## Step 4: citric acid

Citric acid doesn't smell, and you can buy it as a powder. So is it better?

**CaCO3 + C6H8O7 → Ca3(C6H5O7)2 + H2O + CO2**

Balance it. How many grams of citric acid do you need for 5 g of chalk? How much calcium citrate, Ca3(C6H5O7)2, does it make? Then look in the table: does that all dissolve in 1 liter of water?

<details>
<summary>The answer</summary>

3 CaCO3 + **2** C6H8O7 → Ca3(C6H5O7)2 + 3 H2O + 3 CO2

You need 6.4 g of citric acid. It makes 8.3 g of calcium citrate, and only 0.95 g of that dissolves in 1 liter. So you can get rid of one white powder, and find another one in its place!

In real life it often goes well. With extra acid, more of the calcium stays in the water. But with a lot of limescale and only a little water, the new white powder can appear.

</details>

## Step 5: your advice

Write a short text for the box of a new kettle. How often should people clean it in Amsterdam, and in London? With what, and how much? Which numbers do you use, and which ones do you leave out?

<details>
<summary>Think about this</summary>

- A real person doesn't measure 5 grams of limescale. What *can* they see or count?
- More acid than you need works faster, because the last bit of acid is slow.
- If somebody boils twice as much water, what changes?

</details>

## How sure is this?

**From real sources:** the hardness of the water in both cities, and how much calcium citrate dissolves.

**Our choice:** 2 liters a day, and cleaning at 5 grams.

**Left out:**

- Hardness counts magnesium too, and that doesn't make the same chalk. So there is a bit less limescale than we say.
- Not all of the calcium comes out when the water boils. Some of it stays in your tea.
- London is big. The water is not equally hard everywhere.

**Take care:** let the kettle cool down before you clean it. Nobody drinks what is in it. Rinse it well, and boil fresh water once. Never mix vinegar with bleach: that makes a poisonous gas.

## Extra challenges

- Try it for real: put a piece of eggshell in vinegar. Eggshell is almost all CaCO3. What do you see, and what is left after a day?
- Cleaning vinegar has 8% acid, which is about 1.34 mol/L. How much do you need?
- How hard is the water where you live? Your water company knows. How often should you clean your kettle?

<details>
<summary>Some answers</summary>

- You see bubbles of carbon dioxide. After a day or two, only a thin skin is left.
- 75 mL. It is stronger, so you need less.

</details>

Finished, or really stuck? There is a solution as well. Ask your parent or teacher: [this is where they find it](https://github.com/jquanta/jquanta-chemistry#for-parents-and-teachers).

## Where the numbers come from

- Amsterdam: Waternet, [Tap water hardness](https://www.waternet.nl/en/service-and-contact/tap-water/tap-water-hardness/).
- London, 275 mg of CaCO3 in a liter: Wikipedia, [Hard water](https://en.wikipedia.org/wiki/Hard_water).
- Limescale from hot water: Drinking Water Inspectorate, [Water hardness](https://www.dwi.gov.uk/consumers/learn-more-about-your-water/water-hardness-hard-water/).
- Calcium citrate: Wikipedia, [Calcium citrate](https://en.wikipedia.org/wiki/Calcium_citrate).

**Next:** this is the last exercise about chemistry, for now. Do you want to know what all that carbon dioxide from exhausts does in the air? In JQuanta Climate, [Why does the Earth get warmer?](https://jquanta.dev/climate/exercises/docs/level-3/1_why_does_the_earth_get_warmer/why_does_the_earth_get_warmer.html) is about that.
