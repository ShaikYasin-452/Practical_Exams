@echo off
setlocal ENABLEDELAYEDEXPANSION

REM Simple one-shot test runner: compiles and runs JUnit tests
REM Requirements: Java JDK available on PATH (javac/java)

set JUNIT_DIR=.tools
set TARGET_CLASSES=target\classes
set TARGET_TEST_CLASSES=target\test-classes
set JUNIT_JAR=%JUNIT_DIR%\junit-platform-console-standalone.jar
set JUNIT_URL=https://repo1.maven.org/maven2/org/junit/platform/junit-platform-console-standalone/1.10.2/junit-platform-console-standalone-1.10.2.jar

if not exist "%JUNIT_DIR%" mkdir "%JUNIT_DIR%"
if not exist "target" mkdir target
if not exist "%TARGET_CLASSES%" mkdir "%TARGET_CLASSES%"
if not exist "%TARGET_TEST_CLASSES%" mkdir "%TARGET_TEST_CLASSES%"

if not exist "%JUNIT_JAR%" (
  echo Downloading JUnit Console Launcher...
  powershell -NoProfile -ExecutionPolicy Bypass -Command "Invoke-WebRequest -Uri '%JUNIT_URL%' -OutFile '%JUNIT_JAR%' -UseBasicParsing" || goto :error
)

echo Compiling main sources...
javac -d "%TARGET_CLASSES%" src\main\java\Vehicle.java src\main\java\FleetManager.java src\main\java\Main.java || goto :error

echo Compiling test sources...
javac -cp "%JUNIT_JAR%;%TARGET_CLASSES%" -d "%TARGET_TEST_CLASSES%" src\test\java\FleetManagerTest.java src\test\java\MainIntegrationTest.java || goto :error

echo Running tests...
java -jar "%JUNIT_JAR%" execute -cp "%TARGET_CLASSES%;%TARGET_TEST_CLASSES%" --scan-class-path --details tree --disable-banner --fail-if-no-tests || goto :error

echo.
echo All tests completed.
exit /b 0

:error
echo.
echo Tests failed or a step errored. See messages above.
exit /b 1


