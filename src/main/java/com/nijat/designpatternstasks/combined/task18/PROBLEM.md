# Task 18: Smart Home Automation System (Multi-Pattern)

## Problem

You are building a smart home automation system. The system manages various devices across rooms and floors, provides simple commands for complex operations, and integrates third-party devices.

## System Requirements

### 1. Central Hub (Single Point of Control)
The smart home has ONE central hub that:
- Manages all devices
- Provides access point for the entire system
- Cannot be instantiated multiple times

#### 2. Device Creation (Uniform Creation)
The system supports multiple device types:
- **Light**: Can turn on/off, set brightness (0-100%)
- **Thermostat**: Can turn on/off, set temperature
- **SecurityCamera**: Can turn on/off, start/stop recording

All devices share common interface: `turnOn()`, `turnOff()`, `getStatus()`

### 3. Device Grouping (Hierarchical Structure)
Devices are organized hierarchically:
```
SmartHome
├── Floor 1
│   ├── Living Room
│   │   ├── Ceiling Light
│   │   ├── Floor Lamp
│   │   └── Thermostat
│   └── Kitchen
│       ├── Kitchen Light
│       └── Security Camera
└── Floor 2
    └── Bedroom
        ├── Bedroom Light
        └── Thermostat
```

Operations on a group affect all children:
- `turnOn()` on "Floor 1" turns on ALL devices on Floor 1
- `getStatus()` on "Living Room" shows status of all devices in that room

### 4. Device Traversal (Sequential Access)
Need to iterate through all devices in:
- A specific room
- An entire floor
- The whole house

### 5. Scene Modes (Simplified Interface)
Complex operations simplified into single commands:
- **"Goodnight Mode"**: Turn off all lights, set thermostats to 18°C, enable security cameras
- **"Away Mode"**: Turn off all devices, enable all security cameras, start recording
- **"Movie Mode"**: Dim living room lights to 20%, set thermostat to 22°C

### 6. Third-Party Integration (External Devices)
Integrate devices from other manufacturers with different interfaces:

```java
// Third-party Google Nest thermostat - different interface
class GoogleNestThermostat {
    void activate() { }
    void deactivate() { }
    void setTargetTemperature(double temp) { }
    double getCurrentTemperature() { }
}

// Third-party Philips Hue light - different interface
class PhilipsHueLight {
    void switchOn() { }
    void switchOff() { }
    void setBrightnessLevel(int level) { } // 0-255 instead of 0-100
}
```

These must work with your system's standard `SmartDevice` interface.

## Expected Usage

```java
public class MainApp {
    public static void main(String[] args) {
        // Get the singleton hub
        SmartHomeHub hub = SmartHomeHub.getInstance();

        // Create devices using factory
        SmartDevice livingRoomLight = DeviceFactory.createDevice("light", "Living Room Light");
        SmartDevice kitchenLight = DeviceFactory.createDevice("light", "Kitchen Light");
        SmartDevice livingRoomThermostat = DeviceFactory.createDevice("thermostat", "Living Room Thermostat");
        SmartDevice frontCamera = DeviceFactory.createDevice("camera", "Front Door Camera");

        // Adapt third-party devices
        SmartDevice nestThermostat = new GoogleNestAdapter(new GoogleNestThermostat(), "Nest Thermostat");
        SmartDevice hueLight = new PhilipsHueAdapter(new PhilipsHueLight(), "Hue Bedroom Light");

        // Build hierarchy using composite
        DeviceGroup livingRoom = new DeviceGroup("Living Room");
        livingRoom.add(livingRoomLight);
        livingRoom.add(livingRoomThermostat);

        DeviceGroup kitchen = new DeviceGroup("Kitchen");
        kitchen.add(kitchenLight);
        kitchen.add(frontCamera);

        DeviceGroup floor1 = new DeviceGroup("Floor 1");
        floor1.add(livingRoom);
        floor1.add(kitchen);

        DeviceGroup bedroom = new DeviceGroup("Bedroom");
        bedroom.add(hueLight);
        bedroom.add(nestThermostat);

        DeviceGroup floor2 = new DeviceGroup("Floor 2");
        floor2.add(bedroom);

        DeviceGroup home = new DeviceGroup("Home");
        home.add(floor1);
        home.add(floor2);

        // Register with hub
        hub.setHome(home);

        // Composite: Turn on entire floor
        System.out.println("=== Turning on Floor 1 ===");
        floor1.turnOn();
        // Output:
        // [Living Room Light] turned ON
        // [Living Room Thermostat] turned ON
        // [Kitchen Light] turned ON
        // [Front Door Camera] turned ON

        // Iterator: List all devices in home
        System.out.println("\n=== All Devices ===");
        DeviceIterator iterator = home.createIterator();
        while (iterator.hasNext()) {
            SmartDevice device = iterator.next();
            System.out.println("- " + device.getName() + ": " + device.getStatus());
        }

        // Facade: Activate scene mode
        System.out.println("\n=== Activating Goodnight Mode ===");
        SceneController scenes = new SceneController(hub);
        scenes.activateGoodnightMode();
        // Output:
        // [Living Room Light] turned OFF
        // [Kitchen Light] turned OFF
        // [Hue Bedroom Light] turned OFF
        // [Living Room Thermostat] set to 18°C
        // [Nest Thermostat] set to 18°C
        // [Front Door Camera] recording started
    }
}
```

## Components to Implement

### Core
- `SmartDevice` (interface): Common device interface
- `Light`, `Thermostat`, `SecurityCamera`: Concrete devices
- `SmartHomeHub`: Singleton central controller

### Patterns
Identify and implement the appropriate patterns for each requirement.

## Hints

Think about:
- How do you ensure only one hub exists?
- How do you create devices without knowing concrete classes?
- How do you treat individual devices and groups uniformly?
- How do you traverse a hierarchical structure?
- How do you provide simple interface to complex subsystem?
- How do you make incompatible interfaces work together?

## Grading Criteria

- Correct identification and implementation of 6 patterns
- Patterns integrate smoothly
- Third-party devices work seamlessly with native devices
- Scene modes work correctly across all device types