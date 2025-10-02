
---

## 🚀 Task 1 — Design Patterns Showcase

### Implemented Patterns
1. **Observer Pattern** – event notification  
2. **Strategy Pattern** – interchangeable algorithms  
3. **Singleton Pattern** – one instance only  
4. **Factory Pattern** – centralized object creation  
5. **Decorator Pattern** – dynamic responsibilities  
6. **Adapter Pattern** – bridging incompatible interfaces  

Each pattern is implemented with a clean Java class structure and demo usage.

---

## 🚀 Task 2 — Rocket Launch Simulator (Problem 7)

### 🎯 Objective
Simulate a **rocket launch process** with stages, logging, and error handling.

### ✨ Features
- `start_checks` → run pre-launch checks  
- `launch` → begin launch sequence  
- `fast_forward X` → simulate X seconds ahead  
- Stage transitions (PreLaunch → Stage 1 → Stage 2 → Orbit/Failure)  
- Mission **success** (orbit achieved) or **failure** (fuel depleted)  
- **Logging**: console + file (`rocket_log.txt` inside `task2/rocketlaunch/`)  
- **Exception handling** with domain-specific exceptions  

---

### 🧩 Design Patterns Used
- **State Pattern** → each rocket stage = separate state  
- **Command Pattern** → commands implemented as objects (`LaunchCommand`, etc.)  
- **Observer Pattern** → notify ConsoleObserver + LoggerObserver  
- **Singleton** → Logger utility instance  
- **Factory (light use)** → for extensibility in command creation  
- **Decorator / Adapter inspiration** → considered for extensions  

---


