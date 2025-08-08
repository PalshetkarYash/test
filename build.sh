#!/bin/bash

echo "========================================"
echo "E-Mart 2025 - Build and Run Script"
echo "========================================"

echo ""
echo "1. Cleaning, testing, and building the project..."
./mvnw clean package

echo ""
echo "2. Checking if JAR was created..."
JAR_FILE=$(find target -name "E_mart_2025-*.jar" | head -n 1)

if [ -f "$JAR_FILE" ]; then
    echo "✅ JAR file created successfully!"
    echo "📁 Location: $JAR_FILE"
    echo "📊 Size: $(ls -lh "$JAR_FILE" | awk '{print $5}')"
    
    echo ""
    echo "3. Running the application..."
    echo "🚀 Starting E-Mart 2025 on http://localhost:8080"
    echo "📧 Email testing available at http://localhost:8025 (MailHog)"
    echo "🔍 Health check: http://localhost:8080/actuator/health"
    echo ""
    echo "Press Ctrl+C to stop the application"
    echo ""
    
    java -jar "$JAR_FILE"
else
    echo "❌ JAR file creation failed!"
    echo "Please check the build logs above."
fi