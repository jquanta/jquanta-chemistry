# Thanks and sources

JQuanta Chemistry stands on the work of others. These are the people and projects that we thank, and the sources that we used.

## DJUnits

**By Alexander Verbraeck, Peter Knoppers and Wouter Schakel, at Delft University of Technology.**

Without DJUnits, there would be no JQuanta Chemistry. It knows what a mass is, and that a mass divided by a molar mass is an amount of substance.

- Website: [djunits.org](https://djunits.org/manual/)
- Version that we use: 6.1.0
- License: BSD 3-Clause

## JFreeChart

**By David Gilbert and contributors.**

JFreeChart draws all our charts. `SimpleChart` is only a small layer on top.

- Website: [jfree.org/jfreechart](https://www.jfree.org/jfreechart/)
- Version that we use: 1.5.6
- License: GNU LGPL, version 2.1 or later

## Other software

| Project | What it does for us | License |
|---|---|---|
| [JUnit](https://junit.org/) | Runs all our tests | EPL 2.0 |
| [pandoc](https://pandoc.org/) | Makes the web pages of the exercises | GPL 2.0 or later |

## Where our numbers come from

- **Atomic weights:** the conventional values of [IUPAC](https://iupac.org/) and [CIAAW](https://ciaaw.org/). For elements without a standard atomic weight, we use the mass number of the most stable isotope.
- **Densities, melting points and boiling points:** typical published values from the CRC Handbook and the Royal Society of Chemistry periodic table. Gas densities are at 0 °C and 1 atmosphere.
- **Electronegativity:** the Pauling scale.
- **Electrode potentials:** standard reduction potentials at 25 °C, as in school tables.
- **Half-lives:** commonly cited values for school isotopes, such as 5730 years for carbon-14.
- **Body composition:** rounded mass fractions used in school biology: about 65% oxygen, 18% carbon and 10% hydrogen.
- **Cold pack:** the enthalpy of solution of ammonium nitrate, about +25.7 kJ/mol.
- **Lactose-free milk:** milk density and lactose content, and the limits for lactose-free and lactose-reduced, from the Tetra Pak Dairy Processing Handbook; the molar mass of lactose from the NIST Chemistry WebBook; Km of lactase from Dickson, Dickson and Markin (1979, J. Bacteriol. 137); the doses and temperatures of a real dairy from Knudsen and others (2024, International Dairy Journal 154).
- **Mars breathing:** about 0.84 kg of oxygen per person per day, a rounded resting value.

## Jacobus van 't Hoff

Jacobus Henricus van 't Hoff (1852-1911) received the first Nobel Prize in Chemistry. Read more about [his life](https://en.wikipedia.org/wiki/Jacobus_Henricus_van_%27t_Hoff), [his Nobel Prize](https://www.nobelprize.org/prizes/chemistry/1901/hoff/facts/), and his law for [dissolved particles](https://en.wikipedia.org/wiki/Osmotic_pressure).

## Siblings

This library has three siblings, [JQuanta Physics](https://jquanta.dev/physics/), [JQuanta Biology](https://jquanta.dev/biology/) and [JQuanta Maths](https://jquanta.dev/maths/). All of them use Java 25, and have the same way of teaching: questions first. They also share `SimpleChart`, which was first made for JQuanta Physics.
