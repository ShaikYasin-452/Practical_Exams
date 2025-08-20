import java.util.Objects;

/**
 * Immutable snapshot of a vehicle's telemetry.
 */
public final class Vehicle {
    private final String id;
    private final int speedKph;
    private final int engineTempC;
    private final int fuelPercent;

    private Vehicle(String id, int speedKph, int engineTempC, int fuelPercent) {
        this.id = id;
        this.speedKph = speedKph;
        this.engineTempC = engineTempC;
        this.fuelPercent = fuelPercent;
    }

    public static Vehicle of(String id, int speedKph, int engineTempC, int fuelPercent) {
        validateId(id);
        validateSpeed(speedKph);
        validateEngineTemperature(engineTempC);
        validateFuelPercent(fuelPercent);
        return new Vehicle(id, speedKph, engineTempC, fuelPercent);
    }

    private static void validateId(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Vehicle id must be non-empty");
        }
        if (id.length() > 64) {
            throw new IllegalArgumentException("Vehicle id too long");
        }
    }

    private static void validateSpeed(int speedKph) {
        if (speedKph < Thresholds.MIN_REASONABLE_SPEED_KPH || speedKph > Thresholds.MAX_REASONABLE_SPEED_KPH) {
            throw new IllegalArgumentException("Speed out of range: " + speedKph);
        }
    }

    private static void validateEngineTemperature(int engineTempC) {
        if (engineTempC < Thresholds.MIN_ENGINE_TEMPERATURE_CELSIUS || engineTempC > Thresholds.MAX_ENGINE_TEMPERATURE_CELSIUS) {
            throw new IllegalArgumentException("Engine temperature out of range: " + engineTempC);
        }
    }

    private static void validateFuelPercent(int fuelPercent) {
        if (fuelPercent < Thresholds.MIN_FUEL_PERCENT || fuelPercent > Thresholds.MAX_FUEL_PERCENT) {
            throw new IllegalArgumentException("Fuel percent out of range: " + fuelPercent);
        }
    }

    public String getId() { return id; }
    public int getSpeedKph() { return speedKph; }
    public int getEngineTempC() { return engineTempC; }
    public int getFuelPercent() { return fuelPercent; }

    public boolean isEngineTempAlert() {
        return engineTempC > Thresholds.ENGINE_TEMPERATURE_ALERT_CELSIUS;
    }

    public boolean isFuelWarning() {
        return fuelPercent < Thresholds.FUEL_WARNING_PERCENT;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Vehicle vehicle = (Vehicle) o;
        return speedKph == vehicle.speedKph && engineTempC == vehicle.engineTempC && fuelPercent == vehicle.fuelPercent && id.equals(vehicle.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, speedKph, engineTempC, fuelPercent);
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "id='" + id + '\'' +
                ", speedKph=" + speedKph +
                ", engineTempC=" + engineTempC +
                ", fuelPercent=" + fuelPercent +
                '}';
    }
}


