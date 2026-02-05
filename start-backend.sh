#!/bin/bash

echo "==================================="
echo "Starting Document Generation System - Backend"
echo "==================================="

cd backend

echo ""
echo "Building backend..."
mvn clean install -DskipTests

if [ $? -eq 0 ]; then
    echo ""
    echo "Starting Spring Boot application..."
    echo "Backend will be available at: http://localhost:8080"
    echo "H2 Console: http://localhost:8080/h2-console"
    echo ""
    mvn spring-boot:run
else
    echo ""
    echo "Build failed. Please check the errors above."
    exit 1
fi
