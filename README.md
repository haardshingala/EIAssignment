# Task:1 Design Patterns Demo

## Introduction

This project serves as a comprehensive demonstration of six software design patterns implemented in Java. It provides clear and concise examples of how these patterns can be applied to real-world scenarios, showcasing their benefits and practical usage.

## Design Patterns Implemented

The project covers the following design patterns:

1. **Behavioral Patterns**:
   - **Observer Pattern**: Implemented in the `com.task1.behavioral.observer` package. The use case is a Stock Market Notification System.

    ![Class Diagram](classdiagramimages/observer.png)

   - **Strategy Pattern**: Implemented in the `com.task1.behavioral.strategy` package. The use case is a Payment Processing System.

    ![Class Diagram](classdiagramimages/strategy.png)

2. **Creational Patterns**:
   - **Factory Pattern**: Implemented in the `com.task1.creational.factory` package. The use case is a Notification System that creates Email and SMS notifications.

    ![Class Diagram](classdiagramimages/factory.png)

   - **Singleton Pattern**: Implemented in the `com.task1.creational.singleton` package. The use case is an Application Configuration Manager ensuring a single instance.

    ![Class Diagram](classdiagramimages/singleton.png)

3. **Structural Patterns**:
   - **Adapter Pattern**: Implemented in the `com.task1.structural.adapter` package. The use case is a Legacy Temperature Sensor Integration converting Fahrenheit to Celsius.

    ![Class Diagram](classdiagramimages/adapter.png)

   - **Decorator Pattern**: Implemented in the `com.task1.structural.decorator` package. The use case is a Coffee Ordering System allowing dynamic additions like milk and sugar.

    ![Class Diagram](classdiagramimages/decorator.png)

## Features

- Comprehensive implementation of six design patterns in Java  
- Real-world use cases for each pattern  
- Well-structured and modular code organization  
- Intuitive command-line interface for demonstrating the patterns  
- Extensible and customizable design for future additions  

## Getting Started

To run the Design Patterns Demo project, follow these steps:

1. Ensure you have Java Development Kit (JDK) version 8 or higher installed on your system.
2. Clone the repository or download the source code.
3. Open the project in your preferred Java IDE (e.g., IntelliJ IDEA, Eclipse, or Visual Studio Code).
4. Build the project and resolve any dependencies.
5. Run the `Main.java` file located in the `com.task1` package.
6. The console will display a menu with options to choose from. Enter the corresponding number to run the demo for each design pattern.

## Usage

When running the project, the console will display a menu with the following options:

1. Observer Pattern (Stock Market)
2. Strategy Pattern (Payment Processing)
3. Factory Pattern (Notification System)
4. Singleton Pattern (App Config)
5. Adapter Pattern (Temperature Sensor)
6. Decorator Pattern (Coffee Ordering)
0. Exit

Select the desired option by entering the corresponding number. The selected design pattern demo will be executed, and you can observe the output in the console. After each demo, press Enter to return to the main menu.


# Task 2: Rocket Launch Simulator [Mini Project]

## Overview
This project simulates the process of launching a rocket in multiple stages.  
The simulation includes pre-launch checks, launch sequence, stage transitions, and mission outcome (success or failure).  
The system applies multiple design patterns (State, Command, Observer, Singleton) and includes logging and custom exception handling.

### Class Diagram
![Class Diagram](classdiagramimages/task2_rocketlaunch.png)

---

## Table of Contents
- [Features](#features)
- [Technologies Used](#technologies-used)
- [Architecture](#architecture)
- [Instructions](#instructions)
- [Usage](#usage)

---

## Features
- Pre-launch system checks before launch.
- Launch sequence with **Stage 1** and **Stage 2**.
- Automatic stage transitions based on altitude and fuel.
- Command-based controls:
  - `start_checks`
  - `launch`
  - `fast_forward X`
  - `exit`
- Logging of events to both **console** and **file** (`rocket_log.txt`).
- Mission outcomes:
  - **Success**: Orbit achieved (≥ 200 km).
  - **Failure**: Fuel depletion before orbit.
- Robust error handling with custom exceptions.

---

## Technologies Used
- Java
- Object-Oriented Programming (OOP)
- **Design Patterns:**
  - State Pattern
  - Command Pattern
  - Observer Pattern
  - Singleton Pattern (Logger)
- Logging (console + file)
- Git for version control

---

## Architecture
The project is organized into several packages:

- **core**:  
  Rocket model and state classes (`Rocket`, `PreLaunchState`, `StageOneState`, `StageTwoState`, `OrbitState`, `FailureState`).

- **simulation**:  
  Simulator and command classes (`Simulator`, `StartChecksCommand`, `LaunchCommand`, `FastForwardCommand`).

- **observers**:  
  Observer interfaces and implementations (`IObserver`, `ConsoleObserver`, `LoggerObserver`).

- **exceptions**:  
  Custom exception hierarchy (`InvalidCommandException`, `MissionFailureException`, `FuelDepletedException`, `StageTransitionException`).

- **utils**:  
  Logger utility for file/console logging (`Logger`).

---

## Instructions
1. Clone the repository:
   ```bash
   git clone <repository-url>
2. Navigate to the project directory:
   ```bash
   cd EIAssignment
   ```
3. Compile the Java files:
   ```bash
   javac -d bin src/**/*.java
   ```
4. Run the main class:
   ```bash
   java -cp bin Main
   ```
## Usage

### Available commands in the simulator:
- `start_checks` → run pre-launch system checks  
- `launch` → begin launch sequence  
- `fast_forward X` → simulate X seconds into the future  
- `exit` → stop the simulator 

### Example 
```text
=== Rocket Launch Simulator ===
Commands: start_checks, launch, fast_forward X, exit

start_checks
Pre-launch checks complete. All systems Go!

launch
Stage 1 | Fuel: 98% | Altitude: 10 km | Speed: 1000 km/h
Stage 1 | Fuel: 96% | Altitude: 20 km | Speed: 2000 km/h
...
Stage 1 complete. Entering Stage 2.

fast_forward 15
Stage 2 | Fuel: 83% | Altitude: 210 km | Speed: 7500 km/h
Orbit achieved! Mission Successful.

exit
Exiting simulator...
```


## Logs

Logs are automatically saved to:

`task2/com/task2/rocketlaunch/rocket_log.txt`

**Example log:**
```text
[2025-10-02T05:22:08.198993900] [INFO] State changed to: Pre-Launch
[2025-10-02T05:22:24.642013200] [INFO] Pre-launch checks complete. All systems Go!
[2025-10-02T05:22:24.642013200] [INFO] Pre-launch checks executed successfully.
[2025-10-02T05:22:32.660524] [INFO] State changed to: Stage 1
[2025-10-02T05:22:32.663524900] [INFO] Stage 1 | Fuel: 98.0% | Altitude: 10.0 km | Speed: 1000.0 km/h
[2025-10-02T05:22:32.664527600] [INFO] Stage 1 tick processed
```


## Highlights
- Demonstrates multiple design patterns applied together in one system.  
- Clean package separation and SOLID principles.  
- Defensive programming with validations and custom exceptions.  
- Logging to both console and file with log levels.  

---

## Author
**Haard Shingala**  
EI Recruitment Assignment

