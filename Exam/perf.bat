@echo off
setlocal

REM Compile and run the concurrency performance demo
if not exist "target" mkdir target
if not exist "target\classes" mkdir target\classes

echo Compiling sources...
javac -d target\classes ^
  src\main\java\Vehicle.java ^
  src\main\java\FleetManager.java ^
  src\main\java\Main.java ^
  src\main\java\Simulation.java ^
  src\main\java\PerformanceDemo.java || goto :error

echo Running PerformanceDemo...
java -cp target\classes PerformanceDemo
exit /b 0

:error
echo Build failed. Ensure JDK is installed and on PATH.
exit /b 1


