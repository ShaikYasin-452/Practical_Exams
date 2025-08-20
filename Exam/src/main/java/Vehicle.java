import java.util.Objects;

public final class Vehicle {
    private final String id;
    private final double speed;        // km/h
    private final double temperature;  // °C
    private final double fuel;         // %

    public Vehicle(String id, double speed, double temperature, double fuel) {
        this.id = Objects.requireNonNull(id, "id");
        this.speed = speed;
        this.temperature = temperature;
        this.fuel = fuel;
    }

    public String getId() { return id; }
    public double getSpeed() { return speed; }
    public double getTemperature() { return temperature; }
    public double getFuel() { return fuel; }

    /** Parse a CSV line like: V1, 120, 130, 10 */
    public static Vehicle fromCsv(String line) {
        if (line == null) throw new IllegalArgumentException("line is null");
        // split by comma and trim spaces around fields
        String[] parts = line.trim().split("\\s*,\\s*");
        if (parts.length < 4) {
            throw new IllegalArgumentException("Expected 4 fields (id,speed,temp,fuel) but got: " + parts.length);
        }
        String id = parts[0];
        double speed = Double.parseDouble(parts[1]);
        double temp  = Double.parseDouble(parts[2]);
        double fuel  = Double.parseDouble(parts[3]);
        return new Vehicle(id, speed, temp, fuel);
    }

    @Override public String toString() {
        return String.format("[%s] speed=%.2f km/h, temp=%.2f °C, fuel=%.2f%%",
                id, speed, temperature, fuel);
    }
}


