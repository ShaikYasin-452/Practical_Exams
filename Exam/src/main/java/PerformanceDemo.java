import java.util.concurrent.TimeUnit;

/**
 * Compares single-thread vs multi-thread performance by running the same simulation workload.
 */
public class PerformanceDemo {
    public static void main(String[] args) {
        FleetManager manager = new FleetManager();
        // Seed with 1,000 vehicles
        for (int i = 1; i <= 1000; i++) {
            manager.add(new Vehicle("V" + i, 80, 90, 60));
        }

        long durationMs = 2000;

        // Single-thread
        long t0 = System.nanoTime();
        Simulation.run(manager, 1, durationMs);
        long singleMs = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - t0);

        // Multi-thread (e.g., 8 workers)
        long t1 = System.nanoTime();
        Simulation.run(manager, 8, durationMs);
        long multiMs = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - t1);

        System.out.println("Single-thread sim time: " + singleMs + " ms");
        System.out.println("Multi-thread sim time : " + multiMs + " ms");
        System.out.printf("Averages: speed=%.2f, temp=%.2f, fuel=%.2f%n",
                manager.averageSpeed(), manager.averageTemperature(), manager.averageFuel());
    }
}


