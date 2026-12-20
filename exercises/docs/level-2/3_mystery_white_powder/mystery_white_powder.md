# The mystery white powder

**A lab gives you mass percentages. Is the powder salt, sugar, baking soda or chalk?**

![Four jars of white powder](powder.svg)

Four jars of white powder look the same. A lab has measured which elements are in a sample, and how much of each. Your program has to say which powder it is.

- **Level:** 2, from about 15 years old
- **Chemistry:** mass percent, formulas
- **Java:** best-match search
- **You get:** an empty file.

## The chemistry

Each compound has its own mass percentages. Table salt is about 39% sodium and 61% chlorine. Sugar has carbon, hydrogen and oxygen, and no metal. Baking soda has sodium, carbon, hydrogen and oxygen. Chalk has calcium, carbon and oxygen.

`formula.massFraction(Element.Na)` gives the fraction of sodium. Multiply by 100 to get a percentage.

The lab numbers are never exact. So you don't look for a perfect match. You look for the compound whose percentages are *closest*.

## The four powders

| Powder | Formula |
|---|---|
| table salt | NaCl |
| sugar | C12H22O11 |
| baking soda | NaHCO3 |
| chalk | CaCO3 |

## Try these lab results

| carbon | hydrogen | oxygen | sodium | calcium | chlorine | answer |
|---|---|---|---|---|---|---|
| 0 | 0 | 0 | 39.3 | 0 | 60.7 | salt |
| 42.1 | 6.5 | 51.4 | 0 | 0 | 0 | sugar |
| 14.3 | 1.2 | 57.1 | 27.4 | 0 | 0 | baking soda |
| 12.0 | 0 | 48.0 | 0 | 40.0 | 0 | chalk |

## Step 1: the percentages of one compound

Print the mass percentages of table salt. Do they match the first lab row?

## Step 2: the closest match

Write a method `identify` that gets the six percentages, compares them with the four compounds, and returns the closest one.

A simple way to measure "how far" is to add the squares of the differences.

<details>
<summary>Hint</summary>

Loop over the four compounds. For each one, calculate the error. Keep the compound with the smallest error.

</details>

## Extra challenges

- What happens if the lab swaps two numbers by accident? Does your program still give the right powder?
- Add washing soda, Na2CO3, as a fifth candidate. Which lab row would then become harder?

Finished, or really stuck? There is a solution as well. Ask your parent or teacher: [this is where they find it](https://github.com/markhm/vant-hoff-chemistry#for-parents-and-teachers).

**Next:** [Instant cold pack](../4_instant_cold_pack/instant_cold_pack.md).
