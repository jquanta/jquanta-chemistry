package jquanta.chemistry.exercises.examples;

import jquanta.chemistry.electrochemistry.Electrochemistry;
import jquanta.chemistry.elements.Element;
import jquanta.chemistry.formula.Compound;
import jquanta.chemistry.formula.Formula;
import jquanta.chemistry.gases.GasLaws;
import jquanta.chemistry.quantities.Concentration;
import jquanta.chemistry.reaction.Reaction;
import jquanta.chemistry.solutions.Solutions;
import jquanta.chemistry.stoichiometry.Stoichiometry;
import jquanta.common.Rounded;
import jquanta.common.charts.SimpleChart;
import org.djunits.quantity.AmountOfSubstance;
import org.djunits.quantity.Dimensionless;
import org.djunits.quantity.ElectricPotential;
import org.djunits.quantity.Mass;
import org.djunits.quantity.Pressure;
import org.djunits.quantity.Temperature;
import org.djunits.quantity.Volume;
import org.djunits.unit.Unitless;

/**
 * Example: questions from everyday chemistry, and a chart of the periodic table.
 */
public class EverydayChemistry {

    public static void main(String[] args) {
        System.out.println("Water is " + Compound.WATER.molarMass() + ", and table salt is " + Compound.TABLE_SALT.molarMass());

        Formula octane = Formula.of("C8H18");
        Mass petrol = new Mass(37, Mass.Unit.kg);
        Reaction burning = Reaction.unbalanced("C8H18 + O2", "CO2 + H2O").balance();
        Mass exhaust = Stoichiometry.massOfProduct(burning, octane, petrol, Formula.of("CO2"));
        System.out.println("Burning " + Rounded.text(petrol, Mass.Unit.kg) + " of petrol makes "
                + Rounded.text(exhaust, Mass.Unit.kg) + " of carbon dioxide");

        Volume balloon = new Volume(1, Volume.Unit.L);
        AmountOfSubstance gas = GasLaws.amount(new Pressure(1, Pressure.Unit.atm), balloon,
                new Temperature(20, Temperature.Unit.degC));
        System.out.println("A 1 liter balloon holds " + Rounded.text(gas, AmountOfSubstance.Unit.mol) + " of gas");

        System.out.println("A lemon cell of zinc and copper gives "
                + Electrochemistry.cellVoltage(Element.Zn, Element.Cu).format(ElectricPotential.Unit.V));
        System.out.println("0.10 mol/L hydrochloric acid has " + Solutions.phOfStrongAcid(Concentration.ofMolesPerLiter(0.10)));

        SimpleChart chart = new SimpleChart("Melting point of the first 20 elements");
        chart.setXAxis("Atomic number");
        chart.setYAxis("Melting point", Temperature.Unit.K);
        for (int z = 1; z <= 20; z++) {
            Element element = Element.byAtomicNumber(z);
            if (element.hasMeltingPoint()) {
                chart.addPoint("Elements", new Dimensionless(z, Unitless.BASE), element.meltingPointAboveAbsoluteZero());
            }
        }
        chart.show();
    }
}
