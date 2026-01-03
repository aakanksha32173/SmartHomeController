#!/bin/bash

# Compilation script for Smart Home Controller System

echo "Compiling Smart Home Controller System..."

# Create build directory if it doesn't exist
mkdir -p build/classes

# Find all Java files and compile them
find src/main/java -name "*.java" -print0 | xargs -0 javac -d build/classes -sourcepath src/main/java

if [ $? -eq 0 ]; then
    echo "Compilation successful!"
    echo "Class files are in build/classes/"
else
    echo "Compilation failed!"
    exit 1
fi

