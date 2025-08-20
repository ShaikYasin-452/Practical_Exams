import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Aggregates vehicles and provides domain-centric operations.
 */
public final class FleetManager {
    private final List<Vehicle> vehicles;

    public FleetManager(List<Vehicle> vehicles) {
        Objects.requireNonNull(vehicles, "vehicles");
        this.vehicles = Collections.unmodifiableList(new ArrayList<>(vehicles));
    }

    public List<Vehicle> getVehicles() {
        return vehicles;
    }

    public List<Vehicle> vehiclesWithAlerts() {
        List<Vehicle> alerts = new ArrayList<>();
        for (Vehicle v : vehicles) {
            if (v.isEngineTempAlert() || v.isFuelWarning()) {
                alerts.add(v);
            }
        }
        return alerts;
    }
}


