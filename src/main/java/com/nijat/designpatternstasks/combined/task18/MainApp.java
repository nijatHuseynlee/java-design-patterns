package com.nijat.designpatternstasks.combined.task18;

import com.nijat.designpatternstasks.combined.task18.adapter.GoogleNestAdapter;
import com.nijat.designpatternstasks.combined.task18.adapter.PhilipsHueAdapter;
import com.nijat.designpatternstasks.combined.task18.adapter.packages.GoogleNestThermostat;
import com.nijat.designpatternstasks.combined.task18.adapter.packages.PhilipsHueLight;
import com.nijat.designpatternstasks.combined.task18.composite.DeviceGroup;
import com.nijat.designpatternstasks.combined.task18.facade.SceneController;
import com.nijat.designpatternstasks.combined.task18.factory.DeviceFactory;
import com.nijat.designpatternstasks.combined.task18.factory.DeviceType;
import com.nijat.designpatternstasks.combined.task18.factory.SmartDevice;
import com.nijat.designpatternstasks.combined.task18.iterator.DeviceIterator;
import com.nijat.designpatternstasks.combined.task18.singleton.SmartHomeHub;

public class MainApp {
    public static void main(String[] args) {
        // Get the singleton hub
        SmartHomeHub hub = SmartHomeHub.getInstance();

        // Create devices using factory
        SmartDevice livingRoomLight = DeviceFactory.createDevice(DeviceType.LIGHT, "Living Room Light");
        SmartDevice kitchenLight = DeviceFactory.createDevice(DeviceType.LIGHT, "Kitchen Light");
        SmartDevice livingRoomThermostat = DeviceFactory.createDevice(DeviceType.THERMOSTAT, "Living Room Thermostat");
        SmartDevice frontCamera = DeviceFactory.createDevice(DeviceType.SECURITY_DEVICE, "Front Door Camera");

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
