#!/bin/bash

# Java Learning Quest - Compile and Run Script

echo "=========================================="
echo "   Java Learning Quest - Starting..."
echo "=========================================="

# Check if Java is installed
if ! command -v javac &> /dev/null; then
    echo "Error: Java compiler (javac) not found!"
    echo "Please install Java 11 or higher."
    exit 1
fi

# Check Java version
java_version=$(java -version 2>&1 | awk -F '"' '/version/ {print $2}' | cut -d'.' -f1)
if [ "$java_version" -lt 11 ]; then
    echo "Warning: Java 11 or higher is recommended."
    echo "Current version: $(java -version 2>&1 | head -n 1)"
fi

# Compile all Java files
echo ""
echo "Compiling Java files..."
javac *.java

if [ $? -eq 0 ]; then
    echo "✓ Compilation successful!"
    echo ""
    echo "Starting Java Learning Quest..."
    echo "=========================================="
    echo ""
    
    # Run the application
    java JavaLearningApp
else
    echo "✗ Compilation failed!"
    echo "Please check the error messages above."
    exit 1
fi
