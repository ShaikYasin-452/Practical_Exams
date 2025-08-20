## Fleet Telemetry (Java)

Small, clean OOP refactor of a toy fleet-telemetry program. Reads vehicles from a CSV or uses a demo dataset, prints per-vehicle stats, and emits engine-temperature or low-fuel alerts.

### Project layout
```
src/
  Main.java               # CLI entrypoint (thin composition root)
  Vehicle.java            # Immutable domain model with validation & alert helpers
  FleetManager.java       # Aggregates vehicles and domain-centric queries
  CsvVehicleParser.java   # CSV input boundary with schema + error checks
  Thresholds.java         # Centralized thresholds and domain bounds
```

### Requirements
- Java 11+ (JDK) on PATH (`javac`, `java`)
- OS: Windows, macOS, or Linux

### Build
```powershell
javac -d out src/*.java
```

### Run (demo data)
```powershell
java -cp out Main
```

### Run (with CSV)
```powershell
java -cp out Main vehicles.csv
```

### CSV schema
- Header is optional; if present, it should be:
  - `id,speed_kph,engine_temp_c,fuel_percent`
- Each row must have exactly 4 columns.

Example `vehicles.csv`:
```csv
id,speed_kph,engine_temp_c,fuel_percent
0,120,130,10
1,80,90,40
2,0,85,50
```

### Thresholds & validation
- Temperature alert: `engine_temp_c > 110`
- Fuel warning: `fuel_percent < 15`
- Domain bounds (rejects invalid rows):
  - `0 ≤ speed_kph ≤ 400`
  - `-50 ≤ engine_temp_c ≤ 200`
  - `0 ≤ fuel_percent ≤ 100`

All constants live in `Thresholds.java`.

### Error handling
- CSV parsing provides line-numbered IO errors on:
  - Wrong column count (not 4)
  - Non-integer values
  - Domain validation failures (out-of-range)

### Design notes
- Immutable `Vehicle` ensures validated state.
- `FleetManager` centralizes domain queries.
- `CsvVehicleParser` isolates I/O from domain logic.
- `Thresholds` removes magic numbers and enables future configurability.

### Troubleshooting (Windows PowerShell)
- Avoid piping app output to `cat`/`more` (PSReadLine can misbehave). Run directly:
  ```powershell
  java -cp out Main vehicles.csv
  ```
- To capture output reliably:
  ```powershell
  cmd /c "java -cp out Main vehicles.csv > run_output.txt 2>&1 && type run_output.txt"
  ```

### Quick reference
```powershell
# From project root
javac -d out src/*.java
java -cp out Main                 # demo data
java -cp out Main vehicles.csv    # CSV input
```


