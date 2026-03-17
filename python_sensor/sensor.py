import json
import psutil

# Create a dictionary to hold the sensor data
data = {
    "cpu_usage": psutil.cpu_percent(interval=1),
    "status": "Active"
}

# Save the data to a JSON file
with open("data/data.json", "w") as f:
    json.dump(data, f)

# Print a message indicating that the data has been collected and saved
print("Python: Data collected and saved to data.json")