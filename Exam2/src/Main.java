import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // If a CSV path is provided, read from it; otherwise use a small in-memory demo dataset.
        List<Vehicle> vehicles;
        if (args.length > 0) {
            Path csvPath = Path.of(args[0]);
            CsvVehicleParser parser = new CsvVehicleParser();
            try {
                vehicles = parser.read(csvPath);
            } catch (IOException ex) {
                System.err.println("Failed to read CSV: " + ex.getMessage());
                return;
            }
        } else {
            vehicles = demoVehicles();
        }

        FleetManager manager = new FleetManager(vehicles);
        for (Vehicle v : manager.getVehicles()) {
            System.out.println("Vehicle " + v.getId() + " Speed:" + v.getSpeedKph() + " Temp:" + v.getEngineTempC() + " Fuel:" + v.getFuelPercent());
            if (v.isEngineTempAlert()) System.out.println("Alert");
            if (v.isFuelWarning()) System.out.println("Warning");
        }
    }

    private static List<Vehicle> demoVehicles() {
        List<Vehicle> list = new ArrayList<>();
        list.add(Vehicle.of("0", 120, 130, 10));
        list.add(Vehicle.of("1", 80, 90, 40));
        list.add(Vehicle.of("2", 0, 85, 50));
        return list;
    }
}


