import java.util.*;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.function.UnaryOperator;
import java.util.stream.Collectors;

public class FleetManager {
    private final List<Vehicle> vehicles = new ArrayList<>();
    private final ReentrantReadWriteLock rwLock = new ReentrantReadWriteLock();

    public void add(Vehicle v) {
        rwLock.writeLock().lock();
        try {
            vehicles.add(Objects.requireNonNull(v));
        } finally {
            rwLock.writeLock().unlock();
        }
    }

    public void addAll(Collection<Vehicle> vs) { vs.forEach(this::add); }

    public List<Vehicle> getVehicles() {
        rwLock.readLock().lock();
        try {
            return Collections.unmodifiableList(new ArrayList<>(vehicles));
        } finally {
            rwLock.readLock().unlock();
        }
    }

    public double averageSpeed() {
        List<Vehicle> snapshot = snapshot();
        if (snapshot.isEmpty()) throw new IllegalStateException("No vehicles to average");
        return snapshot.stream().mapToDouble(Vehicle::getSpeed).average().orElseThrow();
    }

    public double averageTemperature() {
        List<Vehicle> snapshot = snapshot();
        if (snapshot.isEmpty()) throw new IllegalStateException("No vehicles to average");
        return snapshot.stream().mapToDouble(Vehicle::getTemperature).average().orElseThrow();
    }

    public double averageFuel() {
        List<Vehicle> snapshot = snapshot();
        if (snapshot.isEmpty()) throw new IllegalStateException("No vehicles to average");
        return snapshot.stream().mapToDouble(Vehicle::getFuel).average().orElseThrow();
    }

    /** Per-vehicle alert messages following the given rules. */
    public List<String> generateAlerts() {
        List<String> alerts = new ArrayList<>();
        for (Vehicle v : snapshot()) {
            if (v.getTemperature() >= 110.0) {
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
        String rows = snapshot().stream()
                .map(v -> String.format("%-6s %-12.2f %-12.2f %-8.2f",
                        v.getId(), v.getSpeed(), v.getTemperature(), v.getFuel()))
                .collect(Collectors.joining(System.lineSeparator()));
        return header + System.lineSeparator() + rows;
    }

    /** Thread-safe immutable snapshot of the current vehicles list. */
    public List<Vehicle> snapshot() {
        rwLock.readLock().lock();
        try {
            return new ArrayList<>(vehicles);
        } finally {
            rwLock.readLock().unlock();
        }
    }

    /** Atomically update a vehicle with the given id using the provided updater. */
    public void updateVehicle(String id, UnaryOperator<Vehicle> updater) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(updater, "updater");
        rwLock.writeLock().lock();
        try {
            for (int i = 0; i < vehicles.size(); i++) {
                Vehicle v = vehicles.get(i);
                if (id.equals(v.getId())) {
                    vehicles.set(i, updater.apply(v));
                    return;
                }
            }
        } finally {
            rwLock.writeLock().unlock();
        }
    }
}


