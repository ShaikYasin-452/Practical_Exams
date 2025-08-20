import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class FleetManagerTest {

    @Test
    void vehicleWithTemp120_triggersCriticalOverheating() {
        FleetManager manager = new FleetManager();
        manager.add(new Vehicle("V1", 0, 120, 100));
        List<String> alerts = manager.generateAlerts();
        assertTrue(alerts.stream().anyMatch(a -> a.contains("Critical Overheating")),
                "Expected Critical Overheating alert");
    }

    @Test
    void vehicleWithFuel10_triggersLowFuelWarning() {
        FleetManager manager = new FleetManager();
        manager.add(new Vehicle("V1", 0, 50, 10));
        List<String> alerts = manager.generateAlerts();
        assertTrue(alerts.stream().anyMatch(a -> a.contains("Low Fuel Warning")),
                "Expected Low Fuel Warning alert");
    }

    @Test
    void fleetAverageSpeed_80_90_100_equals90() {
        FleetManager manager = new FleetManager();
        manager.add(new Vehicle("V1", 80, 0, 0));
        manager.add(new Vehicle("V2", 90, 0, 0));
        manager.add(new Vehicle("V3", 100, 0, 0));
        assertEquals(90.0, manager.averageSpeed(), 1e-9);
    }

    @Test
    void boundary_tempExactly110_triggersCriticalOverheating() {
        FleetManager manager = new FleetManager();
        manager.add(new Vehicle("V1", 0, 110, 100));
        List<String> alerts = manager.generateAlerts();
        assertTrue(alerts.stream().anyMatch(a -> a.contains("Critical Overheating")),
                "Expected Critical Overheating at exactly 110°C");
    }

    @Test
    void boundary_fuelExactly15_noWarning() {
        FleetManager manager = new FleetManager();
        manager.add(new Vehicle("V1", 0, 50, 15));
        List<String> alerts = manager.generateAlerts();
        assertTrue(alerts.isEmpty(), "No alert expected at exactly 15% fuel");
    }

    @Test
    void emptyDataset_averagesThrowException() {
        FleetManager manager = new FleetManager();
        Executable speed = manager::averageSpeed;
        Executable temp = manager::averageTemperature;
        Executable fuel = manager::averageFuel;
        assertThrows(IllegalStateException.class, speed);
        assertThrows(IllegalStateException.class, temp);
        assertThrows(IllegalStateException.class, fuel);
    }
}


