# Breathing on Mars

**How much water must a Mars habitat split by electrolysis each day to keep four astronauts breathing, and how much electrical energy does it take?**

![A habitat on Mars with a water splitter](mars.svg)

On Mars there is almost no oxygen in the air. A habitat has to make it. One way is to split water: the oxygen is for breathing, and the hydrogen can be stored or used as fuel.

- **Level:** 3, from about 17 years old
- **Chemistry:** stoichiometry, electrolysis, Faraday's law
- **Java:** design the whole program
- **You get:** an empty file. You design the program yourself.

No single formula gives the answer. Split the question into small steps, and write a method for each step.

## The numbers

| | |
|---|---|
| Astronauts | 4 |
| Oxygen per person per day | 0.84 kg |
| Electrolysis | 2 H2O → 2 H2 + O2 |
| Electrons per O2 molecule | 4 |
| Voltage for splitting water | 1.23 V |

A person uses about 0.84 kg of oxygen a day. That is a rounded resting value. Real astronauts use more when they work hard.

## Step 1: how much oxygen?

Four astronauts need four times 0.84 kg. Turn that mass into moles with the molar mass of O2.

## Step 2: how much water?

The balanced equation says that two moles of water make one mole of oxygen. So you need twice as many moles of water as of oxygen. Then turn those moles into a mass.

<details>
<summary>The answer</summary>

About 3.8 kg of water a day.

</details>

## Step 3: how much energy?

Making one oxygen molecule takes 4 electrons. `Electrochemistry.energyForElectrons` gives the energy of that many moles of electrons at 1.23 V.

<details>
<summary>The answer</summary>

About 50 megajoules (50 MJ) a day, or 14 kilowatt-hours. That is the electrical energy of the splitting itself. A real machine needs more, because it is not 100% efficient, and because the habitat also has to keep the water liquid and the air moving.

</details>

## Extra challenges

- How much hydrogen comes out of the same electrolysis? Could that be useful on Mars?
- If the habitat has solar panels that give 2 kW, how many hours a day must they run just for the oxygen?

Finished, or really stuck? There is a solution as well. Ask your parent or teacher: [this is where they find it](https://github.com/jquanta/jquanta-chemistry#for-parents-and-teachers).

**Next:** [Descaling the kettle](../2_descaling_the_kettle/descaling_the_kettle.md).
