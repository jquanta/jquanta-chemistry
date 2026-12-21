# The better lemon battery

**Which pair of metals gives the highest voltage, and why do modern batteries use lithium?**

![A lemon with two metal electrodes](lemon.svg)

A lemon, a nail of zinc and a coin of copper can light a small clock, if you put enough lemons in a row. JQuanta Physics has an exercise about counting those lemons: [Charge a phone with lemons](https://github.com/jquanta/jquanta-physics). Here you choose the metals.

- **Level:** 2, from about 15 years old
- **Chemistry:** standard electrode potentials, galvanic cells
- **Java:** a loop in a loop
- **You get:** the numbers. You decide which methods you need.

## The chemistry: two metals, one voltage

Every metal has a standard reduction potential. A more negative metal gives electrons more easily, so it is the minus pole of the battery. The voltage of a cell is the difference:

**E = E(plus pole) − E(minus pole)**

Zinc with copper gives 1.10 V. That is the classic lemon cell. Lithium has a potential of −3.04 V, and gold has +1.50 V. Together they give 4.54 V.

Lithium is also light. That is why batteries for phones use it: a high voltage, and not much mass.

`Electrochemistry.cellVoltage` gives the voltage of two metals. `Electrochemistry.hasPotential` tells you whether we have a value.

## Your metals

Use the metals that the library knows:

lithium, potassium, calcium, sodium, magnesium, aluminium, zinc, iron, nickel, tin, lead, copper, silver, gold.

A real lemon is not a standard cell, so the voltage that you measure is lower. The *order* of the pairs stays the same.

## Step 1: zinc and copper

Print the voltage of zinc and copper. Is it about 1.10 V?

## Step 2: every pair

Loop over the metals, and inside that loop over the metals again. Skip a metal with itself. Keep the pair with the highest `cellVoltage`.

<details>
<summary>Hint</summary>

```java
for (int i = 0; i < metals.length; i++) {
    for (int j = i + 1; j < metals.length; j++) {
        // compare this pair with the best one so far
    }
}
```

</details>

<details>
<summary>The answer</summary>

Lithium and gold, 4.54 V. Lithium and platinum is close behind.

</details>

## Step 3: why not gold?

Gold gives a high voltage with lithium. Why don't phone batteries use gold?

<details>
<summary>The answer</summary>

Gold is heavy and expensive. Lithium is light. A battery has to be small, light and cheap, not only high in voltage.

</details>

## Extra challenges

- Which pair of *kitchen* metals gives the highest voltage? Leave lithium, potassium, calcium and sodium out: they react with water.
- Draw a chart of the voltage of zinc against every other metal, with [`SimpleChart`](../../drawing_a_chart.md).

Finished, or really stuck? There is a solution as well. Ask your parent or teacher: [this is where they find it](https://github.com/jquanta/jquanta-chemistry#for-parents-and-teachers).

**Next:** [Drop by drop](../2_drop_by_drop/drop_by_drop.md).
