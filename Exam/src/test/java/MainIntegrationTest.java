import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainIntegrationTest {

    @Test
    void main_readsCsvAndPrintsAlertsAndAverages() throws Exception {
        String csv = "# id, speed(km/h), temp(°C), fuel(%)\n" +
                "V1, 120, 130, 10\n" +
                "V2, 80,  90,  40\n" +
                "V3, 0,   85,  50\n";
        Path tempCsv = Files.createTempFile("vehicles", ".csv");
        Files.writeString(tempCsv, csv);

        PrintStream originalOut = System.out;
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        System.setOut(new PrintStream(baos));
        try {
            Main.main(new String[]{tempCsv.toString()});
        } finally {
            System.setOut(originalOut);
        }

        String output = baos.toString();
        assertTrue(output.contains("Vehicles Loaded: 3"));
        assertTrue(output.contains("Average Speed"));
        assertTrue(output.contains("Critical Overheating"));
        assertTrue(output.contains("Low Fuel Warning"));
    }
}


