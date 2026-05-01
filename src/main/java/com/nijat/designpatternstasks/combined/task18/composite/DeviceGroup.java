package com.nijat.designpatternstasks.combined.task18.composite;

import com.nijat.designpatternstasks.combined.task18.factory.Device;
import com.nijat.designpatternstasks.combined.task18.factory.SmartDevice;
import com.nijat.designpatternstasks.combined.task18.iterator.AbstractDeviceGroupIterator;

import java.util.List;


public class DeviceGroup extends AbstractDeviceGroupIterator implements Device {
    private String name;

    public DeviceGroup(String name) {
        this.name = name;
    }

    public void add(Device device) {
        devices.add(device);
    }

    public void remove(Device device) {
        devices.remove(device);
    }

    public void turnOn() {
        for(Device device: devices) {
            device.turnOn();
        }
    }

    @Override
    public void turnOff() {
        for(Device device: devices) {
            device.turnOff();
        }
    }

    @Override
    public boolean getStatus() {
        for (Device device: devices) {
            if(device.getStatus()) {
                return true;
            }
        }

        return false;
    }
}
