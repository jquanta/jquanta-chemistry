# Descaling the kettle

**How much vinegar dissolves the limescale in a kettle, and how much carbon dioxide bubbles out?**

![A kettle with limescale and a bottle of vinegar](kettle.svg)

Hard water leaves a white crust in the kettle. Vinegar dissolves it, and the kettle foams. How much vinegar do you need, and how much gas is that foam?

- **Level:** 3, from about 17 years old
- **Chemistry:** acid-carbonate reactions, molarity, gas volume
- **Java:** design the whole program
- **You get:** an empty file. You design the program yourself.

**Take care:** nobody drinks the vinegar afterwards. Rinse the kettle well.

## The chemistry

Limescale is calcium carbonate. Vinegar is acetic acid in water:

**CaCO3 + 2 CH3COOH → Ca(CH3COO)2 + H2O + CO2**

The equation is not balanced yet. Count the atoms, or let `Reaction.balance` do it.

The kettle has 5.0 g of scale. Vinegar is 0.83 mol/L acetic acid. The gas comes out at 20 °C and 1 atmosphere.

## Step 1: the balanced reaction

Balance the equation. You should find that one mole of chalk needs two moles of acid.

## Step 2: how much vinegar?

Turn 5.0 g of chalk into moles. The equation says how many moles of acid you need. `Concentration.volumeFor` turns those moles into a volume of vinegar.

<details>
<summary>The answer</summary>

A bit more than 100 mL. That is why people pour a mug of vinegar into a kettle, not a teaspoon.

</details>

## Step 3: how much gas?

The equation says that one mole of chalk makes one mole of carbon dioxide. `GasLaws.volume` turns those moles into a volume at 20 °C and 1 atmosphere.

<details>
<summary>The answer</summary>

More than a litre of gas. That is why a kettle foams when you descale it.

</details>

## Extra challenges

- What if the kettle has 12 g of scale?
- What if you use a stronger descaler of 1.5 mol/L? How much less liquid do you need?

Finished, or really stuck? There is a solution as well. Ask your parent or teacher: [this is where they find it](https://github.com/markhm/vant-hoff-chemistry#for-parents-and-teachers).
