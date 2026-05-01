package com.nijat.designpatternstasks.combined.task18.factory;

public class DeviceFactory {
    public static SmartDevice createDevice(DeviceType type, String name) {
        if(type == null) {
            throw new IllegalArgumentException("Device Type cannot be null");
        }

        if(name == null) {
            throw new IllegalArgumentException("Device Name cannot be null");
        }

        return switch (type) {
            case DeviceType.LIGHT -> new Light(name);
            case DeviceType.THERMOSTAT -> new Thermostat(name);
            case DeviceType.SECURITY_DEVICE -> new SecurityCamera(name);
            default -> throw new IllegalArgumentException("Invalid Device Type");
        };
    }
}
