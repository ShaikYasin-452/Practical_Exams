import java.util.concurrent.TimeUnit;

/**
 * Centralized thresholds and domain constraints to avoid magic numbers
 * and to make business rules explicit and testable.
 */
public final class Thresholds {
    private Thresholds() {}

    // Business alert thresholds
    public static final int ENGINE_TEMPERATURE_ALERT_CELSIUS = 110; // Alert above this temperature
    public static final int FUEL_WARNING_PERCENT = 15;               // Warning below this fuel level

    // Domain constraints and sanity bounds
    public static final int MIN_REASONABLE_SPEED_KPH = 0;
    public static final int MAX_REASONABLE_SPEED_KPH = 400;

    public static final int MIN_ENGINE_TEMPERATURE_CELSIUS = -50;
    public static final int MAX_ENGINE_TEMPERATURE_CELSIUS = 200;

    public static final int MIN_FUEL_PERCENT = 0;
    public static final int MAX_FUEL_PERCENT = 100;

    // Time-related constants for future use (e.g., polling intervals)
    public static final long DEFAULT_POLL_INTERVAL_MS = TimeUnit.SECONDS.toMillis(5);
}


