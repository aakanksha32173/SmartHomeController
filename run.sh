#!/bin/bash

# Run script for Smart Home Controller System

echo "Starting Smart Home Controller System..."

# Check if classes are compiled
if [ ! -d "build/classes" ]; then
    echo "Classes not found. Compiling first..."
    ./compile.sh
fi

# Run the application
java -cp build/classes com.smarthome.SmartHomeApplication

