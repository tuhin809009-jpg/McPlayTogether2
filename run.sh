#!/bin/bash
# Run the Life Simulator game

# Compile first if needed
if [ ! -d "out" ]; then
    echo "Compiling first..."
    ./compile.sh
fi

echo "Starting Life Simulator..."
java -cp out com.lifesim.LifeSimGame
