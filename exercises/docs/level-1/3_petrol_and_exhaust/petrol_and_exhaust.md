# A tank of petrol vs. its exhaust

**50 liters of petrol weighs about 37 kg. How can burning it produce more than 110 kg of carbon dioxide?**

![A fuel tank of 37 kg and a heavier cloud of exhaust](petrol.svg)

Petrol seems to disappear in the engine. The tank gets lighter, and a cloud comes out of the exhaust. But the cloud is heavier than the petrol that you burned. Where does the extra mass come from?

- **Level:** 1, from about 13 years old
- **Chemistry:** balancing equations, conservation of mass, stoichiometry
- **Java:** using the library
- **You get:** a program with two empty methods.

## The chemistry: nothing disappears

Petrol does not vanish. It reacts with oxygen from the air. The carbon and hydrogen stay, and oxygen atoms join them. That is why the exhaust is heavier than the fuel.

We model petrol as octane, C8H18. Burning it is:

**C8H18 + O2 → CO2 + H2O**

That equation is not balanced yet. Count the atoms on both sides, and you will see why.

Mass is conserved. If 37 kg of octane burns, the carbon dioxide plus the water weigh 37 kg *plus* the oxygen that came from the air.

## Before you start

1. Open `exercises/src/main/java/jquanta/chemistry/exercises/level1/PetrolAndExhaust.java`.
2. Run it. Both answers are still `null`.

## Step 1: balance the reaction

Finish `balancedBurning`. The library can balance the equation for you:

```java
return Reaction.unbalanced("C8H18 + O2", "CO2 + H2O").balance();
```

You should get **2 C8H18 + 25 O2 → 16 CO2 + 18 H2O**.

Why 25 oxygen molecules? Because 16 CO2 and 18 H2O together need 50 oxygen atoms, and each O2 has two.

## Step 2: from 37 kg to carbon dioxide

Finish `carbonDioxideFrom`. Use `Stoichiometry.massOfProduct`. First the petrol becomes moles, then the equation says how many moles of CO2 you get, then those moles become a mass.

<details>
<summary>Hint</summary>

```java
return Stoichiometry.massOfProduct(
        balancedBurning(), Formula.of("C8H18"), petrol,
        Formula.of("CO2"));
```

</details>

The answer is about 114 kg. The extra 77 kg is oxygen from the air. The water in the exhaust weighs extra as well.

## Extra challenges

- How many kilograms of oxygen does the engine take from the air to burn 37 kg of octane?
- How many kilograms of water come out of the exhaust?

Finished, or really stuck? There is a solution as well. Ask your parent or teacher: [this is where they find it](https://github.com/jquanta/jquanta-chemistry#for-parents-and-teachers).

Next exercise: [Inflate a balloon with baking soda](../4_baking_soda_balloon/baking_soda_balloon.md)
