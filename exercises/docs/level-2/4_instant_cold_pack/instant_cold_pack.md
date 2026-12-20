# Instant cold pack

**How many grams of salt does it take to chill a 250 mL sports pack by 15 °C?**

![A cold pack with a thermometer going down](cold.svg)

A sports cold pack stays at room temperature until you squeeze it. Then a bag of water breaks, a salt dissolves, and the pack gets cold. How much salt do you need?

- **Level:** 2, from about 15 years old
- **Chemistry:** enthalpy of solution, heat capacity
- **Java:** combining formulas
- **You get:** an empty file.

**Take care:** ammonium nitrate is an oxidizer. Use a school cold pack, or a teacher demonstration, not a large amount at home.

## The chemistry

A cold pack is water and a salt that takes heat when it dissolves. We use ammonium nitrate, NH4NO3, which takes 25.7 kJ per mole.

The water has to lose heat to get colder:

**q = m × c × ΔT**

`Thermochemistry.heatOfWater` does that. Then `Thermochemistry.massForHeat` finds the mass of salt that takes that heat.

We model the pack as 250 mL of water, with a density of 1 kg/L, so 250 grams.

## Step 1: how much heat?

How much energy must 250 g of water lose to cool by 15 °C? Water needs 4186 J to warm 1 kg by 1 degree, so 0.250 kg by 15 degrees is about 15,700 J.

## Step 2: how much salt?

One mole of ammonium nitrate takes 25,700 J. How many moles is 15,700 J, and how many grams is that?

<details>
<summary>The answer</summary>

About 49 g. That is a handful of salt in a small pack.

</details>

## Extra challenges

- How many grams do you need to cool the same pack by 20 °C?
- A larger pack of 500 mL, cooled by 15 °C: twice as much water, so twice as much salt?

Finished, or really stuck? There is a solution as well. Ask your parent or teacher: [this is where they find it](https://github.com/markhm/vant-hoff-chemistry#for-parents-and-teachers).

**Next:** [Breathing on Mars](../../level-3/1_breathing_on_mars/breathing_on_mars.md).
