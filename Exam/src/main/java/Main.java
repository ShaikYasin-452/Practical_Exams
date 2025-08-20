import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Path csvPath = Paths.get(args.length > 0 ? args[0] : "vehicles.csv");
        FleetManager manager = new FleetManager();

        List<String> badLines = new ArrayList<>();
        try (BufferedReader br = Files.newBufferedReader(csvPath, StandardCharsets.UTF_8)) {
            String line;
            int lineNo = 0;
            while ((line = br.readLine()) != null) {
                lineNo++;
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) continue; // ignore comments/blank lines
                try {
                    manager.add(Vehicle.fromCsv(line));
                } catch (Exception ex) {
                    badLines.add("Line " + lineNo + ": \"" + line + "\" -> " + ex.getMessage());
                }
            }
        } catch (IOException e) {
            System.err.println("Failed to read: " + csvPath.toAbsolutePath());
            e.printStackTrace();
            System.exit(1);
        }

        // Report any skipped lines (non-fatal)
        if (!badLines.isEmpty()) {
            System.err.println("Skipped malformed lines:");
            badLines.forEach(System.err::println);
            System.err.println();
        }

        // Print table
        System.out.println("Vehicles Loaded: " + manager.getVehicles().size());
        if (!manager.getVehicles().isEmpty()) {
            System.out.println(manager.formatTable());
        }

        // Averages
        System.out.println();
        try {
            System.out.printf("Average Speed       : %.2f km/h%n", manager.averageSpeed());
            System.out.printf("Average Temperature : %.2f °C%n", manager.averageTemperature());
            System.out.printf("Average Fuel        : %.2f %%%n", manager.averageFuel());
        } catch (IllegalStateException ex) {
            System.out.println("No averages: " + ex.getMessage());
        }

        // Alerts
        System.out.println();
        System.out.println("Alerts:");
        List<String> alerts = manager.generateAlerts();
        if (alerts.isEmpty()) {
            System.out.println("None");
        } else {
            alerts.forEach(System.out::println);
        }
    }
}


