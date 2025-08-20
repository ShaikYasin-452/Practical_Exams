import java.util.List;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * Simulates vehicles updating their telemetry concurrently using an ExecutorService.
 */
public class Simulation {

    public static void run(FleetManager manager, int numWorkers, long durationMillis) {
        ExecutorService pool = Executors.newFixedThreadPool(numWorkers);
        Random random = new Random(42);
        List<Vehicle> initial = manager.snapshot();
        if (initial.isEmpty()) return;

        long endAt = System.currentTimeMillis() + durationMillis;
        for (int t = 0; t < numWorkers; t++) {
            pool.submit(() -> {
                while (System.currentTimeMillis() < endAt) {
                    Vehicle picked = initial.get(random.nextInt(initial.size()));
                    manager.updateVehicle(picked.getId(), v -> new Vehicle(
                            v.getId(),
                            Math.max(0, v.getSpeed() + random.nextGaussian() * 5),
                            v.getTemperature() + random.nextGaussian() * 2,
                            Math.max(0, Math.min(100, v.getFuel() - Math.abs(random.nextGaussian())))
                    ));
                    // Occasionally read aggregates
                    manager.averageSpeed();
                    manager.averageTemperature();
                    manager.averageFuel();
                }
            });
        }

        pool.shutdown();
        try {
            pool.awaitTermination(durationMillis + 2000, TimeUnit.MILLISECONDS);
        } catch (InterruptedException ignored) { }
    }
}


