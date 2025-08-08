@echo off

echo ========================================
echo E-Mart 2025 - Build and Run Script
echo ========================================

echo.
echo 1. Cleaning previous builds...
call mvn clean

echo.
echo 2. Running tests...
call mvn test

echo.
echo 3. Building JAR file...
call mvn package -DskipTests

echo.
echo 4. Checking if JAR was created...
if exist "target\E_mart_2025-0.0.1-SNAPSHOT.jar" (
    echo ✅ JAR file created successfully!
    echo 📁 Location: target\E_mart_2025-0.0.1-SNAPSHOT.jar
    echo 📊 Size: 
    dir "target\E_mart_2025-0.0.1-SNAPSHOT.jar" | find "E_mart_2025-0.0.1-SNAPSHOT.jar"
    
    echo.
    echo 5. Running the application...
    echo 🚀 Starting E-Mart 2025 on http://localhost:8080
    echo 📧 Email testing available at http://localhost:8025 (MailHog)
    echo 🔍 Health check: http://localhost:8080/actuator/health
    echo.
    echo Press Ctrl+C to stop the application
    echo.
    
    java -jar target\E_mart_2025-0.0.1-SNAPSHOT.jar
) else (
    echo ❌ JAR file creation failed!
    echo Please check the build logs above.
    pause
)