package be.vinci.future.service;

import java.util.Random;

/**
 * Utility class for simulating network delays in services.
 */
public class SimulationUtil {

    private static final Random random = new Random();

    private SimulationUtil() {
        // Utility class - prevent instantiation
    }

    /**
     * Simulates a random network delay.
     *
     * @param milliseconds the base delay duration in milliseconds
     */
    public static void simulateDelay(int milliseconds) {
        try {
            Thread.sleep(milliseconds + random.nextInt(50));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
