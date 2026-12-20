package vanthoff.chemistry;

import org.djunits.quantity.ElectricCharge;
import org.djunits.quantity.Pressure;
import org.djunits.quantity.SIQuantity;
import org.djunits.quantity.Temperature;
import org.djunits.quantity.Volume;
import org.djunits.util.Constants;

/**
 * Constants that our formulas need and that DJUnits does not have, or that chemistry writes in its own way.
 *
 * Look in {@link Constants} first: Avogadro's number, Boltzmann's constant and many others are there.
 */
public final class ChemicalConstants {

    /** The gas constant, in J/(mol K). It follows exactly from two constants of DJUnits. */
    public static final SIQuantity GAS_CONSTANT = Constants.AVOGADRO.multiply(Constants.BOLTZMANN);

    /**
     * Faraday's constant: the charge of one mole of electrons, 96485 C/mol. DJUnits stores it as the unit "faraday".
     */
    public static final ElectricCharge FARADAY = new ElectricCharge(1, ElectricCharge.Unit.F);

    /** Room temperature, 25 degrees Celsius. Many tables of density and electrode potential use this. */
    public static final Temperature ROOM_TEMPERATURE = new Temperature(25, Temperature.Unit.degC);

    /** Standard pressure of 1 atmosphere, which school chemistry still uses for gas volumes. */
    public static final Pressure STANDARD_PRESSURE = new Pressure(1, Pressure.Unit.atm);

    /** The freezing point of water. */
    public static final Temperature FREEZING_POINT = new Temperature(0, Temperature.Unit.degC);

    /**
     * How much space one mole of an ideal gas takes at 0 degrees Celsius and 1 atmosphere: 22.414 liters.
     * At room temperature it is about 24.5 liters.
     */
    public static final Volume MOLAR_VOLUME_STP = new Volume(22.414, Volume.Unit.L);

    /** Specific heat of liquid water, in J/(kg K). */
    public static final SIQuantity WATER_SPECIFIC_HEAT = SIQuantity.of(4186, "m2/s2K");

    private ChemicalConstants() {
    }
}
