# Breathing on Mars

**How many solar cells and how big a tank do four astronauts need to keep breathing on Mars, also in a dust storm?**

![A habitat on Mars with a water splitter](mars.svg)

The air on Mars is thin, and there is almost no oxygen in it. So four astronauts have to make their own. They melt ice from the ground, and split the water with electricity from solar cells. The oxygen is for breathing.

Then a dust storm comes. The sky gets dark, for weeks. Your design has to keep them alive.

- **Level:** 3, from about 17 years old
- **Chemistry:** electrolysis, Faraday's constant, stoichiometry
- **Java:** design the whole program
- **You get:** an empty file, `exercises/src/main/java/jquanta/chemistry/exercises/level3/BreathingOnMars.java`. You design the program yourself.

**Guess first:** how many solar cells do they need, only for breathing? As much as a door (2 m²), a big room (20 m²) or a football field (7,000 m²)?

## The numbers

| | |
|---|---|
| Oxygen for one astronaut | 0.84 kg a day |
| Splitting water | 2 H2O → 2 H2 + O2 |
| Electrons for each O2 | 4 |
| Lowest voltage that splits water | 1.23 V |
| Machine in the space station | 3,573 W, makes 9.2 kg of oxygen a day |
| MOXIE, a small machine that worked on Mars | 300 W, makes 12 g of oxygen an hour |
| Solar cells on Mars, on a clear day | 1.7 kWh per m² |
| Solar cells on Mars, in a dust storm | 1.0 kWh per m² |

## Step 1: oxygen and water

How much oxygen do four astronauts need in a day? How much water must you split for that, and how much hydrogen is left?

<details>
<summary>The answer</summary>

3.36 kg of oxygen, from 3.78 kg of water. That leaves 0.42 kg of hydrogen. So it takes less than 4 liters of water a day.

</details>

## Step 2: the least energy

The four electrons of each O2 must go through at least 1.23 V. `Electrochemistry.energyForElectrons` gives the energy. How much is it in a day, in kilowatt-hours?

<details>
<summary>The answer</summary>

49.8 MJ, or 13.8 kWh. No machine that splits water with electricity alone can do it with much less. That is a law of nature, not a matter of a clever engineer.

</details>

## Step 3: real machines

Now take the two real machines. How much energy does each of them use for 1 kg of oxygen? And for four astronauts for a day?

<details>
<summary>The answer</summary>

| | For 1 kg | For a day |
|---|---|---|
| The least energy | 4.1 kWh | 13.8 kWh |
| Space station | 9.3 kWh | 31.3 kWh |
| MOXIE | 25.0 kWh | 84.0 kWh |

The machine of the space station uses more than twice the least energy. The rest becomes heat.

MOXIE uses even more, and you would need twelve of them. But MOXIE was only a test, as big as a microwave oven. And it needs no water: it takes the oxygen out of the carbon dioxide in the air of Mars. So there is a choice: dig for ice, or use more power.

</details>

## Step 4: solar cells

Choose the machine of the space station. How many square meters of solar cells do you need on a clear day? And in a storm?

<details>
<summary>The answer</summary>

18.4 m² on a clear day, and 31.3 m² in a storm. So a big room is the right guess. And this is only for breathing: heating, light, food and radio come on top of that.

</details>

## Step 5: your design

You have two ways to survive a storm of 60 days:

- **more solar cells**, so you make enough oxygen even in the dust
- **a tank** that you fill on clear days, and use in the storm

Or a bit of both. Write a method that tells you how many kilograms of oxygen must be in the tank, for a given number of square meters. Draw a chart, and choose. Then also ask: how many clear days does it take to fill that tank?

<details>
<summary>Hint</summary>

Each day in the storm, the machine makes less than they breathe. What is missing comes out of the tank, 60 times.

On a clear day the machine makes *more* than they breathe. That is what goes into the tank.

</details>

<details>
<summary>What the chart should look like</summary>

![More solar cells need a smaller tank: from 79 kg at 19 square meters to nothing at 32](tank_chart.png)

</details>

<details>
<summary>The answer</summary>

| Solar cells | Tank | Days to fill it |
|---|---|---|
| 20 m² | 73 kg | 253 |
| 24 m² | 47 kg | 46 |
| 28 m² | 21 kg | 12 |
| 32 m² | nothing | – |

There is no single right answer. But 20 m² is a bad idea: it takes 253 days to fill the tank, and the next storm may come sooner. And with 32 m² and no tank, everybody is in trouble when the machine breaks. A good engineer takes some of both. What do you choose, and why?

</details>

## Step 6: get your water back

There is hydrogen left, and the air of Mars is almost all carbon dioxide. Together they can make water:

**CO2 + H2 → CH4 + H2O**

This is the *Sabatier reaction*. It isn't balanced yet. How much water do you get back each day, and how much of the 3.78 kg is that?

<details>
<summary>The answer</summary>

CO2 + 4 H2 → CH4 + 2 H2O. That gives 1.89 kg of water, exactly half of what you split. The other half of the hydrogen is now in CH4, methane. That is a rocket fuel. You could use it to go home.

</details>

## How sure is this?

**From real sources:** the oxygen for an astronaut, both machines, and the sunlight on Mars.

**Our choice:** a storm of 60 days. The biggest storms on Mars can last for months.

**Left out:**

- The numbers for the solar cells are for very good cells at the place where the rover Perseverance drives, worked out by scientists with a computer. Real cells make less, and dust falls on them. So the real design is bigger.
- Batteries for the night, the energy to dig and melt the ice, and pumps.
- In a very bad storm it gets even darker. In 2018 the rover Opportunity lost its power in such a storm, and never woke up.
- A day on Mars is 40 minutes longer than ours.

## Extra challenges

- An astronaut who works hard uses 1.5 times as much oxygen. What does that do to your design?
- How big is your tank? Put the oxygen at 200 times the pressure of our air, and 20 °C.
- Take MOXIE instead. How many square meters do you need in a storm?

<details>
<summary>Some answers</summary>

- Everything that has to do with oxygen gets 1.5 times as big: 27.6 m² on a clear day, and 47.0 m² in a storm.
- 47 kg of oxygen takes about 180 liters, the size of a bathtub. At such a high pressure a real gas is a bit different, so it is not exact.
- 84 m², because each kilogram takes 25 kWh.

</details>

Finished, or really stuck? There is a solution as well. Ask your parent or teacher: [this is where they find it](https://github.com/jquanta/jquanta-chemistry#for-parents-and-teachers).

## Where the numbers come from

- Oxygen for an astronaut: NASA, [Environmental control and life support system](https://www.nasa.gov/wp-content/uploads/2025/08/g-657270-59-hp-environmental-control-and-life-support-system-eclss.pdf).
- The machine in the space station: NASA, [Oxygen generation assembly](https://ntrs.nasa.gov/api/citations/20080036243/downloads/20080036243.pdf).
- MOXIE: NASA, [Oxygen-generating experiment completes Mars mission](https://www.nasa.gov/missions/mars-2020-perseverance/nasas-oxygen-generating-experiment-moxie-completes-mars-mission/). Its power: Wikipedia, [Mars Oxygen ISRU Experiment](https://en.wikipedia.org/wiki/Mars_Oxygen_ISRU_Experiment).
- Solar cells on Mars: [a study of solar energy at Jezero crater](https://arxiv.org/pdf/2110.14757).
- Water from hydrogen: Wikipedia, [Sabatier reaction](https://en.wikipedia.org/wiki/Sabatier_reaction).
- Long storms: Wikipedia, [Dust storms on Mars](https://en.wikipedia.org/wiki/Dust_storms_on_Mars). The end of Opportunity: NASA, [Opportunity](https://science.nasa.gov/mission/mer-opportunity/).

**Next:** [Descaling the kettle](../2_descaling_the_kettle/descaling_the_kettle.md).
