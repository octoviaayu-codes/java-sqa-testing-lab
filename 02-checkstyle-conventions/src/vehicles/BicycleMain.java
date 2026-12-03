package vehicles;

/**
 * Main application class for Bicycle testing.
 */
public final class BicycleMain {

    /** Default initial cadence. */
    private static final int INITIAL_CADENCE = 10;

    /** Default initial speed. */
    private static final int INITIAL_SPEED = 20;

    /** Default initial gear. */
    private static final int INITIAL_GEAR = 1;

    /**
     * Private constructor to prevent instantiation of utility class.
     */
    private BicycleMain() {
    }

    /**
     * Main method.
     *
     * @param args command-line arguments
     */
    public static void main(final String[] args) {
        final Bicycle bike = new Bicycle(INITIAL_CADENCE,
                                         INITIAL_SPEED,
                                         INITIAL_GEAR);
        System.out.println("We have a new bicycle with speed = "
            + bike.getSpeed()
            + ", cadence = "
            + bike.getCadence()
            + ", gear = "
            + bike.getGear());
    }
}


