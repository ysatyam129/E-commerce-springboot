@echo off
echo Starting Spring Boot E-commerce Application...
echo.

REM Check if Java is available
java -version >nul 2>&1
if errorlevel 1 (
    echo Error: Java is not installed or not in PATH
    echo Please install Java 17 or later
    pause
    exit /b 1
)

echo Java found. Starting application...
echo.

REM Clean and package the application
call .\mvnw.cmd clean package -DskipTests

REM Check if build was successful
if errorlevel 1 (
    echo Build failed! Check the errors above.
    pause
    exit /b 1
)

REM Run the Spring Boot application
call .\mvnw.cmd spring-boot:run

echo.
echo Application stopped.
pause
