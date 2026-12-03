package vehicles;

/**
 * Bicycle class representation conforming to Checkstyle standards.
 */
public class Bicycle {

    /** The cadence of the bicycle. */
    private int cadence;

    /** The gear of the bicycle. */
    private int gear;

    /** The speed of the bicycle. */
    private int speed;

    /**
     * Constructs a new Bicycle.
     *
     * @param startCadence initial cadence
     * @param startSpeed initial speed
     * @param startGear initial gear
     */
    public Bicycle(final int startCadence, final int startSpeed,
                   final int startGear) {
        this.gear = startGear;
        this.cadence = startCadence;
        this.speed = startSpeed;
    }

    /**
     * Sets cadence.
     *
     * @param newValue new cadence value
     */
    public void setCadence(final int newValue) {
        this.cadence = newValue;
    }

    /**
     * Sets gear.
     *
     * @param newValue new gear value
     */
    public void setGear(final int newValue) {
        this.gear = newValue;
    }

    /**
     * Sets speed.
     *
     * @param newValue new speed value
     */
    public void setSpeed(final int newValue) {
        this.speed = newValue;
    }

    /**
     * Gets gear.
     *
     * @return current gear
     */
    public int getGear() {
        return this.gear;
    }

    /**
     * Gets cadence.
     *
     * @return current cadence
     */
    public int getCadence() {
        return this.cadence;
    }

    /**
     * Gets speed.
     *
     * @return current speed
     */
    public int getSpeed() {
        return this.speed;
    }

    /**
     * Applies brake decrement.
     *
     * @param decrement value to decrease speed
     */
    public void applyBrake(final int decrement) {
        this.speed -= decrement;
    }

    /**
     * Increases speed.
     *
     * @param increment value to increase speed
     */
    public void speedUp(final int increment) {
        this.speed += increment;
    }
}

