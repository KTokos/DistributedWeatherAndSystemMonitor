# Distributed System Monitor

A multi-language (Polyglot) application that demonstrates inter-process communication between Python, Java, and PHP. This project simulates a real-world microservice architecture where different languages handle specific tasks.

## The Architecture
- **Python (Sensor):** Gathers system metrics (CPU usage) using `psutil`.
- **Java (Engine):** Processes raw data and adds timestamps/logs.
- **PHP (Dashboard):** Serves a web interface to visualize the processed data.

## Project Structure
```text
.
├── data/               # Shared data exchange (JSON & Text)
├── python_sensor/      # Python data collector
├── java_engine/        # Java processing logic
├── web_dashboard/      # PHP web frontend
├── run_all.sh          # Automation script
└── README.md