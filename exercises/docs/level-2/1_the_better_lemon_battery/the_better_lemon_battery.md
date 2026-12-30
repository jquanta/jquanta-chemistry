# The better lemon battery

**Which metals make the best battery, and where does its energy come from?**

![A lemon with two metal electrodes](lemon.svg)

Push a zinc nail and a copper coin into a lemon, and you have a battery. It is a weak one. How many lemons does it take to charge a phone? JQuanta Physics [finds out](https://jquanta.dev/physics/exercises/docs/level-1/8_charge_a_phone_with_lemons/charge_a_phone_with_lemons.html).

Can you do better with other metals? And why does everybody use lithium?

- **Level:** 2, from about 15 years old
- **Chemistry:** electrode potentials, Faraday's constant
- **Java:** a loop in a loop
- **You get:** a list of metals and two constants. You write the methods yourself.

**Guess first:** where does the energy of a lemon battery come from: the lemon, the zinc or the copper?

## The chemistry: a tug-of-war for electrons

A metal can give away electrons. Some metals do that easily, such as lithium and zinc. Others hold on to them, such as copper and gold. Put two different metals in a sour liquid and connect them with a wire. The electrons then run through the wire, from the metal that gives them easily to the other one. That is an electric current.

The *electrode potential* tells you how strongly a metal pulls at electrons. The voltage of the battery is the difference between the two:

**voltage = potential of the plus pole − potential of the minus pole**

Zinc has −0.76 V and copper has +0.34 V. Together that is 1.10 V.

## Before you start

Open `exercises/src/main/java/jquanta/chemistry/exercises/level2/TheBetterLemonBattery.java`. `METALS` has the 14 metals that the library knows a voltage for.

## Step 1: the best pair

Write a method that tries every pair of metals and keeps the one with the highest voltage. Test the method with zinc and copper first.

<details>
<summary>Hint</summary>

`Electrochemistry.cellVoltage(one, other)` gives the voltage. This visits every pair once:

```java
for (int i = 0; i < metals.size(); i++) {
    for (int j = i + 1; j < metals.size(); j++) {
        // is this pair better than the best one so far?
    }
}
```

</details>

<details>
<summary>The answer</summary>

Lithium and gold, with 4.54 V.

</details>

Would you push lithium into a lemon? Better not. Lithium, potassium, calcium and sodium react with water, and some of them catch fire. Leave them out, and run your method again.

<details>
<summary>The answer</summary>

Magnesium and silver, with 3.17 V. That is almost three times as much as zinc and copper.

</details>

## Step 2: how long does it last?

Voltage is only half of the story. A battery is empty when its minus pole is used up: every atom has given its electrons away. So how much electric charge is in 1 gram of metal?

1. How many moles of metal is 1 gram?
2. How many moles of electrons is that? One lithium atom gives 1 electron, and one zinc atom gives 2. You find them all in [`ELECTRONS`](https://github.com/jquanta/jquanta-chemistry/blob/master/exercises/src/main/java/jquanta/chemistry/exercises/level2/TheBetterLemonBattery.java#L21-L22).
3. One mole of electrons has a charge of 96,485 coulombs. That is *Faraday's constant*, `ChemicalConstants.FARADAY`.

People who make batteries count in ampere-hours (Ah). 1 Ah is 3,600 coulombs: a current of 1 ampere for 1 hour. Print the charge in 1 gram for each metal in `ELECTRONS`.

<details>
<summary>The answer</summary>

| 1 gram of | Charge |
|---|---|
| Lithium | 3.86 Ah |
| Aluminum | 2.98 Ah |
| Magnesium | 2.21 Ah |
| Calcium | 1.34 Ah |
| Sodium | 1.17 Ah |
| Iron | 0.96 Ah |
| Zinc | 0.82 Ah |
| Potassium | 0.69 Ah |

A lithium atom gives only one electron, but it is so light that a gram has very many atoms.

</details>

## Step 3: the most energy in a gram

Energy is charge times voltage. `Electrochemistry.electricalEnergy` calculates it. Take copper as the plus pole each time. Which metal wins now? Draw your answer with [`SimpleChart`](../../drawing_a_chart.md): the charge along the bottom, and the voltage up the side.

<details>
<summary>What the chart should look like</summary>

![Six metals, with their charge and their voltage. Lithium is alone in the top right corner](metals_chart.png)

</details>

<details>
<summary>The answer</summary>

| 1 gram of | Voltage with copper | Energy |
|---|---|---|
| Lithium | 3.38 V | 13.1 Wh |
| Magnesium | 2.71 V | 6.0 Wh |
| Aluminum | 2.00 V | 6.0 Wh |
| Calcium | 3.21 V | 4.3 Wh |
| Sodium | 3.05 V | 3.6 Wh |
| Potassium | 3.26 V | 2.2 Wh |
| Zinc | 1.10 V | 0.9 Wh |
| Iron | 0.78 V | 0.7 Wh |

Lithium wins twice: a high voltage, *and* a lot of charge in a gram. That is why it is in your phone. Zinc gives fourteen times less.

</details>

## Step 4: what does the lemon do?

A lemon battery gives about 1 milliampere. Calculate how long 1 gram of zinc can do that. Then look at your guess again.

<details>
<summary>The answer</summary>

0.82 Ah ÷ 0.001 A = 820 hours, which is 34 days.

The energy comes from the zinc. Its atoms go into the juice, one by one, and the nail gets thinner. Copper isn't used up at all. The lemon is needed too: its juice closes the circuit, and its acid takes up the electrons at the copper. But the lemon isn't "full of electricity". A potato works as well.

</details>

## How sure is this?

**From real sources:** the potentials of the metals, and what people measured with real lemons.

**Left out:**

- In a real lemon you measure about 0.9 V, and not 1.10 V. There is no dissolved copper in a lemon. So at the copper, the acid takes the electrons, and becomes hydrogen gas.
- A layer of rust can protect aluminum and magnesium. So real batteries of these metals give a lower voltage.
- Real lithium batteries don't have copper or gold as a plus pole, and the weight of all the other parts counts as well. That is why a real battery has 0.2 to 0.3 Wh in a gram, and not 13.

## Extra challenges

- One lemon gives 0.9 V. A red LED needs about 1.8 V, so how many lemons do you put in a row? Try it, and find out why most people need more.
- Gold gives a higher voltage than copper. How many percent more energy does that give with lithium? Would you buy that phone?
- Lead is in the battery of many cars. Each atom gives 2 electrons. How much charge is in 1 gram?

<details>
<summary>Some answers</summary>

- Two should be enough. But as soon as the LED takes current, the voltage of each lemon goes down. So take three or four.
- 34% more: 4.54 V instead of 3.38 V. But for each gram of lithium you need 9.5 grams of gold. That is heavy, and very expensive.
- 0.26 Ah, fifteen times less than lithium. A car doesn't mind a heavy battery, and lead is cheap.

</details>

Finished, or really stuck? There is a solution as well. Ask your parent or teacher: [this is where they find it](https://github.com/jquanta/jquanta-chemistry#for-parents-and-teachers).

## Where the numbers come from

- The potentials: Wikipedia, [Standard electrode potential (data page)](https://en.wikipedia.org/wiki/Standard_electrode_potential_(data_page)).
- What happens in a real lemon, with 0.9 V and about 1 mA: Wikipedia, [Lemon battery](https://en.wikipedia.org/wiki/Lemon_battery).
- The energy in a real lithium battery: Wikipedia, [Lithium-ion battery](https://en.wikipedia.org/wiki/Lithium-ion_battery).

**Next:** [Drop by drop](../2_drop_by_drop/drop_by_drop.md).
