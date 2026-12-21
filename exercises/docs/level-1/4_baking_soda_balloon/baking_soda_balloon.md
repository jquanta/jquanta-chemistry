# Inflate a balloon with baking soda

**How many grams of baking soda and how much vinegar do you need to fill a 1-liter balloon?**

![A bottle with vinegar and baking soda, and a balloon on top](balloon.svg)

If you pour vinegar on baking soda, it foams. The foam is carbon dioxide. Put a balloon on the bottle, and the gas inflates it. But how much of each do you need for a balloon of 1 liter?

- **Level:** 1, from about 13 years old
- **Chemistry:** limiting reagent, ideal gas law
- **Java:** combining formulas
- **You get:** a program with empty methods.

You can try this in the kitchen. Take care: nobody drinks the mixture.

## The chemistry

Baking soda and vinegar make carbon dioxide:

**NaHCO3 + CH3COOH → CH3COONa + H2O + CO2**

One mole of baking soda makes one mole of carbon dioxide. If you have enough vinegar, the baking soda decides how much gas you get. If you have too little vinegar, the vinegar decides. The one that runs out first is the *limiting reagent*.

A gas fills a volume that depends on the pressure and the temperature. The ideal gas law says:

**p × V = n × R × T**

`GasLaws.amount` does that calculation for you.

## Before you start

1. Open `exercises/src/main/java/jquanta/chemistry/exercises/level1/BakingSodaBalloon.java`.
2. Run it. Both answers are still `null`.

## Step 1: how much gas is 1 liter?

A balloon of 1 liter at 1 atmosphere and 20 °C holds a certain number of moles. Use `GasLaws.amount`.

<details>
<summary>Hint</summary>

```java
AmountOfSubstance gas = GasLaws.amount(
        new Pressure(1, Pressure.Unit.atm),
        balloon,
        new Temperature(20, Temperature.Unit.degC));
```

</details>

One mole of gas at 0 °C and 1 atmosphere fills 22.4 liters. At 20 °C it fills a bit more, so 1 liter is a bit less than 1/22 of a mole.

## Step 2: baking soda and vinegar

The moles of gas are also the moles of baking soda. The mass of baking soda is that amount times its molar mass.

Vinegar in the kitchen is about 0.83 mol/L acetic acid. `Concentration.volumeFor` tells you how much vinegar holds the moles that you need.

<details>
<summary>The answers</summary>

About 3.5 g of baking soda, and about 50 mL of vinegar.

</details>

## Extra challenges

- How much baking soda do you need for a balloon of 2 liters?
- If you use only 20 mL of vinegar, how large can the balloon become?

Finished, or really stuck? There is a solution as well. Ask your parent or teacher: [this is where they find it](https://github.com/markhm/vant-hoff-chemistry#for-parents-and-teachers).

Next exercise: [The better lemon battery](../../level-2/1_the_better_lemon_battery/the_better_lemon_battery.md)
