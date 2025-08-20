import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Simple CSV reader for vehicle data. Expected header:
 * id,speed_kph,engine_temp_c,fuel_percent
 */
public final class CsvVehicleParser {
    public List<Vehicle> read(Path csvPath) throws IOException {
        List<Vehicle> vehicles = new ArrayList<>();

        try (BufferedReader reader = Files.newBufferedReader(csvPath, StandardCharsets.UTF_8)) {
            String line = reader.readLine();
            if (line == null) {
                return vehicles;
            }
            boolean hasHeader = isHeader(line);
            if (!hasHeader) {
                parseLineIntoVehicles(line, vehicles, 1);
            }
            int lineNumber = hasHeader ? 2 : 2; // if header present, next line is #2; otherwise we consumed #1
            while ((line = reader.readLine()) != null) {
                parseLineIntoVehicles(line, vehicles, lineNumber++);
            }
        }
        return vehicles;
    }

    private static boolean isHeader(String line) {
        String normalized = line.trim().toLowerCase();
        return normalized.startsWith("id,") || normalized.contains("speed_kph");
    }

    private static void parseLineIntoVehicles(String line, List<Vehicle> vehicles, int lineNumber) throws IOException {
        if (line == null || line.isBlank()) {
            return;
        }
        String[] parts = line.split(",");
        if (parts.length != 4) {
            throw new IOException("Invalid CSV format at line " + lineNumber + ": expected 4 columns, got " + parts.length);
        }
        String id = parts[0].trim();
        int speed = parseIntStrict(parts[1].trim(), "speed_kph", lineNumber);
        int temp = parseIntStrict(parts[2].trim(), "engine_temp_c", lineNumber);
        int fuel = parseIntStrict(parts[3].trim(), "fuel_percent", lineNumber);
        try {
            vehicles.add(Vehicle.of(id, speed, temp, fuel));
        } catch (IllegalArgumentException ex) {
            throw new IOException("Domain validation failed at line " + lineNumber + ": " + ex.getMessage(), ex);
        }
    }

    private static int parseIntStrict(String value, String column, int lineNumber) throws IOException {
        try {
            if (value.startsWith("+") && value.length() > 1) {
                value = value.substring(1);
            }
            return Integer.parseInt(value);
        } catch (NumberFormatException ex) {
            throw new IOException("Invalid integer for '" + column + "' at line " + lineNumber + ": '" + value + "'", ex);
        }
    }
}


