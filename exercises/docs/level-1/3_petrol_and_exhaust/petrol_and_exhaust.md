# Petrol and exhaust

**A car burns 37 kg of petrol. How heavy is what comes out of the exhaust?**

![A can with 37 kg of petrol, a car, and a cloud with a question mark](petrol.svg)

You fill up the car with 50 liters of petrol. (Americans say *gasoline*.) That weighs 37 kg. After 800 km the tank is empty. The petrol is gone, and all that came out of the car was a warm, almost invisible gas. How heavy is that gas?

- **Level:** 1, from about 13 years old
- **Chemistry:** balancing a reaction, conservation of mass
- **Java:** calling the methods of a library
- **You get:** a program with four empty methods.

**Guess first:** is it less than 37 kg, exactly 37 kg, or more?

## The chemistry: atoms change partners

Burning is a reaction with oxygen. The molecules break, and their atoms find new partners. But no atom disappears, and no atom is made.

Petrol is a mix of many liquids. We take one of them: octane, C8H18. Each molecule has 8 carbon atoms and 18 hydrogen atoms. When it burns:

- each carbon atom takes 2 oxygen atoms, and becomes carbon dioxide, **CO2**
- every 2 hydrogen atoms take 1 oxygen atom, and become water, **H2O**

## Before you start

1. Open `exercises/src/main/java/jquanta/chemistry/exercises/level1/PetrolAndExhaust.java`.
2. Run it. All answers are still `null`.

There is a test file as well: `PetrolAndExhaustTest.java`. Switch a test on when you start a step.

## Step 1: count the atoms

First do it on paper. Take **one** molecule of C8H18.

1. How many CO2 does it make? And how many H2O?
2. How many oxygen atoms are in those together?
3. Oxygen comes from the air as O2. So how many O2 is that?

<details>
<summary>The answer</summary>

1. 8 carbon atoms make 8 CO2. 18 hydrogen atoms make 9 H2O.
2. 8 × 2 + 9 × 1 = 25 oxygen atoms.
3. 12 and a half O2. Half a molecule is not possible, so take two molecules of petrol. Then you need 25 O2.

So the reaction is: **2 C8H18 + 25 O2 → 16 CO2 + 18 H2O**

</details>

The library can count for you. Finish `burning`, and see if it agrees with you.

<details>
<summary>Hint</summary>

```java
Reaction.unbalanced("C8H18 + O2", "CO2 + H2O").balance()
```

</details>

## Step 2: weigh the exhaust

Finish `made`: how much of a product do you get, if you burn this much petrol? It works for carbon dioxide and for water.

`Stoichiometry.massOfProduct` does this for any reaction. *Stoichiometry* is a difficult word for a simple idea: count how much goes in, and you know how much comes out.

<details>
<summary>Hint</summary>

Give it the reaction, what you burn, how much of it, and what you want to know:

```java
return Stoichiometry.massOfProduct(
        burning(), PETROL, petrol, product);
```

</details>

<details>
<summary>The answer</summary>

114 kg of carbon dioxide and 52.5 kg of water. Together that is 166.6 kg: more than four times as heavy as the petrol!

</details>

## Step 3: where does the extra weight come from?

You put in 37 kg, and 166.6 kg comes out. That can't be right. Or can it? What else goes into the engine?

Finish `oxygenFor`. You know from step 1 that each C8H18 needs 12.5 O2.

<details>
<summary>Hint</summary>

Go from kilograms to moles, then to moles of oxygen, and back to kilograms:

```java
AmountOfSubstance moles =
        PETROL.molarMass().amountIn(petrol);
```

```java
OXYGEN.molarMass().multiply(moles.scaleBy(12.5))
```

</details>

<details>
<summary>The answer</summary>

129.6 kg of oxygen, out of the air. Now add it up:

| | Weight |
|---|---|
| In: petrol | 37.0 kg |
| In: oxygen | 129.6 kg |
| **In, together** | **166.6 kg** |
| Out: carbon dioxide | 114.0 kg |
| Out: water | 52.5 kg |
| **Out, together** | **166.6 kg** |

Do you get 166.5 when you add up what comes out? That is only because we rounded the numbers.

It fits. The car carries only the petrol, and takes the oxygen from the air while it drives. That oxygen is the biggest part of what comes out.

This is the law of *conservation of mass*: in a reaction, no weight is lost, and no weight is made.

</details>

## Step 4: how big is the cloud?

114 kg of gas. Does it fit in the car, in your bedroom, or in a sports hall? Guess, and then finish `cloud`. A gas law gives you the volume.

<details>
<summary>Hint</summary>

```java
GasLaws.volume(moles, AIR, OUTSIDE)
```

`moles` is an `AmountOfSubstance`. You find it with the molar mass of `CARBON_DIOXIDE`.

</details>

<details>
<summary>The answer</summary>

62.3 cubic meters. That is a room of 5 by 5 meters and 2.5 meters high, filled with pure carbon dioxide.

This car drives 833 km on its tank. So for every kilometer it leaves 75 liters of carbon dioxide behind, and that weighs 137 grams. You don't see it, because carbon dioxide has no color.

</details>

## How sure is this?

**Check it with a real source:** the American environment agency EPA says that 1 gallon of petrol makes 8,887 grams of carbon dioxide. That is 2.35 kg for every liter. Our program gives 114 ÷ 50 = 2.28 kg. That is only 3% less.

**Our choice:** 1 liter of petrol weighs 0.74 kg, and the car uses 6 liters for every 100 km.

**Left out:**

- Petrol is not only octane. Other liquids in it have a bit more carbon for each hydrogen. That is why the real number is a bit higher.
- An engine doesn't burn everything perfectly. A little carbon monoxide and soot come out as well.
- A lot of nitrogen from the air goes through the engine too. Almost all of it comes out just as it went in, so we don't count it.

## Extra challenges

- Air is 23% oxygen by weight. How many kilograms of *air* go through the engine for one tank?
- A cooker burns natural gas, CH4. How much carbon dioxide does 1 kg of it make? Is that more or less than 1 kg of petrol?
- Hydrogen, H2, is a fuel as well. What comes out of the exhaust then?

<details>
<summary>Some answers</summary>

- 563 kg, a lot more than the driver, the passengers and all their bags.
- 2.74 kg. 1 kg of petrol makes 3.08 kg. Natural gas has more hydrogen, so more of it becomes water.
- Only water: 8.9 kg for every kg of hydrogen.

</details>

Finished, or really stuck? There is a solution as well. Ask your parent or teacher: [this is where they find it](https://github.com/jquanta/jquanta-chemistry#for-parents-and-teachers).

## Where the numbers come from

- Carbon dioxide from a gallon of petrol, and where the oxygen comes from: US Environmental Protection Agency, [Greenhouse gas emissions from a typical passenger vehicle](https://www.epa.gov/greenvehicles/greenhouse-gas-emissions-typical-passenger-vehicle).
- The density of petrol (0.71 to 0.77 kg per liter): Wikipedia, [Gasoline](https://en.wikipedia.org/wiki/Gasoline).
- Oxygen in the air, 23% by weight: Wikipedia, [Atmosphere of Earth](https://en.wikipedia.org/wiki/Atmosphere_of_Earth).

**Next:** [Inflate a balloon with baking soda](../4_baking_soda_balloon/baking_soda_balloon.md).
