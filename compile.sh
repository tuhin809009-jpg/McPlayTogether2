#!/bin/bash
# Compile the Life Simulator game
# No external dependencies required - pure Java!

echo "Compiling Life Simulator..."

# Create output directory
mkdir -p out

# Find all Java source files and compile
find src -name "*.java" > sources.txt
javac -d out @sources.txt

if [ $? -eq 0 ]; then
    echo "Compilation successful!"
    echo "Run with: ./run.sh"
    rm sources.txt
else
    echo "Compilation failed!"
    rm sources.txt
    exit 1
fi
