#!/bin/bash

# 1. Navigate to data folder and ensure files exist (to avoid errors)
mkdir ~p data
touch data/data.json data/processed.txt

echo "--- Starting Python Sensor ---"

# Using the Arch system-packaged Python
python python_sensor/sensor.py

echo "--- Starting Java Engine ---"

# Compile and run Java from its directory
cd java_engine
javac Processor.java
java Processor
cd ..

echo "--- Launching PHP Dashboard ---"
echo "Project is live! Access it at http://localhost:8000"
echo "Press Ctrl+C to stop all processes."

# Run PHP server from the dashboard folder
cd web_dashboard
php -S localhost:8000