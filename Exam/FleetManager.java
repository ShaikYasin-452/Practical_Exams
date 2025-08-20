import java.util.*;
import java.util.stream.Collectors;

public class FleetManager {
    private final List<Vehicle> vehicles = new ArrayList<>();

    public void add(Vehicle v) { vehicles.add(Objects.requireNonNull(v)); }

    public void addAll(Collection<Vehicle> vs) { vs.forEach(this::add); }

    public List<Vehicle> getVehicles() {
        return Collections.unmodifiableList(vehicles);
    }

    public double averageSpeed() {
        return vehicles.stream().mapToDouble(Vehicle::getSpeed).average().orElse(0.0);
    }

    public double averageTemperature() {
        return vehicles.stream().mapToDouble(Vehicle::getTemperature).average().orElse(0.0);
    }

    public double averageFuel() {
        return vehicles.stream().mapToDouble(Vehicle::getFuel).average().orElse(0.0);
    }

    /** Per-vehicle alert messages following the given rules. */
    public List<String> generateAlerts() {
        List<String> alerts = new ArrayList<>();
        for (Vehicle v : vehicles) {
            if (v.getTemperature() > 110.0) {
                alerts.add(String.format("[%s] Critical Overheating (%.2f °C)", v.getId(), v.getTemperature()));
            }
            if (v.getFuel() < 15.0) {
                alerts.add(String.format("[%s] Low Fuel Warning (%.2f%%)", v.getId(), v.getFuel()));
            }
        }
        return alerts;
    }

    /** Optional: pretty table for vehicles. */
    public String formatTable() {
        String header = String.format("%-6s %-12s %-12s %-8s", "ID", "Speed(km/h)", "Temp(°C)", "Fuel(%)");
        String rows = vehicles.stream()
                .map(v -> String.format("%-6s %-12.2f %-12.2f %-8.2f",
                        v.getId(), v.getSpeed(), v.getTemperature(), v.getFuel()))
                .collect(Collectors.joining(System.lineSeparator()));
        return header + System.lineSeparator() + rows;
    }
}


