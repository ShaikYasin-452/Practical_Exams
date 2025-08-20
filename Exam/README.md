## Introduction

This is a small Java CLI app that reads vehicle telemetry from a CSV file, prints a formatted table, computes averages, and emits alerts.

- Critical Overheating: temperature ≥ 110 °C
- Low Fuel Warning: fuel < 15 %

CSV is resilient to whitespace, blank lines, and lines starting with `#` (comments).

Requirements:
- Java 11+ (JDK)
- Optional: Maven (for `mvn test`), otherwise use the provided `test.bat` to run tests without Maven


## Explanation of classes/functions

### `Vehicle`
- Fields: `id` (String), `speed` (double, km/h), `temperature` (double, °C), `fuel` (double, %)
- `Vehicle.fromCsv(String line)`: Parses a CSV line like `V1, 120, 130, 10` (trims spaces, throws on malformed input)
- Getters: `getId()`, `getSpeed()`, `getTemperature()`, `getFuel()`
- `toString()`: Friendly display string

### `FleetManager`
- `add(Vehicle)` / `addAll(Collection<Vehicle>)`: Manage vehicles in memory
- `getVehicles()`: Returns an unmodifiable view of the list
- `averageSpeed()` / `averageTemperature()` / `averageFuel()`:
  - Returns the mean of the respective metric
  - Throws `IllegalStateException` if the dataset is empty
- `generateAlerts()`: Returns a list of alert messages per vehicle
  - Critical Overheating when `temperature >= 110.0`
  - Low Fuel Warning when `fuel < 15.0`
- `formatTable()`: Returns a formatted table string for all vehicles

### `Main`
- CLI entry point. Usage: `java Main <path-to-csv>`
- If no argument is provided, it looks for `vehicles.csv` in the current folder
- Skips comments/blank lines, reports malformed lines to stderr, prints:
  - Number of vehicles and a table
  - Averages (or a message if dataset is empty)
  - Alerts (or `None` if no alerts)


## How to run

### Option A: Run the app quickly (no Maven)
From the project root:

```powershell
javac -d target\classes src\main\java\Vehicle.java src\main\java\FleetManager.java src\main\java\Main.java
java -cp target\classes Main vehicles.csv
```

If you omit the filename, it defaults to `vehicles.csv` in the current directory.

### Option B: Using Maven (optional)

```powershell
mvn -q package
java -cp target\classes Main vehicles.csv
```


## How to run tests

### Easiest (single command, no Maven required)
From the project root:

```powershell
cmd /c test.bat
```

This downloads the JUnit Console Launcher (once), compiles sources and tests, and executes all tests.

### With Maven

```powershell
mvn -q test
```

### In IDE (VS Code / IntelliJ)
- Open the project as a Maven project
- Run tests from the Testing view (VS Code) or via right‑click on test classes (IntelliJ)


## Sample Input/Output

### Sample CSV (`vehicles.csv`)

```text
# id, speed(km/h), temp(°C), fuel(%)
V1, 120, 130, 10
V2, 80,  90,  40
V3, 0,   85,  50
```

### Expected output

```text
Vehicles Loaded: 3
ID     Speed(km/h) Temp(°C)     Fuel(%)
V1     120.00      130.00       10.00
V2     80.00       90.00        40.00
V3     0.00        85.00        50.00

Average Speed       : 66.67 km/h
Average Temperature : 101.67 °C
Average Fuel        : 33.33 %

Alerts:
[V1] Critical Overheating (130.00 °C)
[V1] Low Fuel Warning (10.00%)
```

## Concurrency

- Telemetry updates are simulated concurrently using `ExecutorService` in `Simulation.java`.
- `FleetManager` uses a `ReentrantReadWriteLock` to guard the internal vehicle list and provide consistent snapshots for aggregation.
- `PerformanceDemo.java` compares a single-thread run vs a multi-thread run over a fixed time window and prints timings.

Run the performance demo:

```powershell
cmd /c perf.bat
```



