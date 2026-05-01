package com.nijat.designpatternstasks.combined.task18.iterator;

import com.nijat.designpatternstasks.combined.task18.factory.Device;
import com.nijat.designpatternstasks.combined.task18.factory.SmartDevice;

import java.util.ArrayList;
import java.util.List;

public abstract class AbstractDeviceGroupIterator {
    protected List<Device> devices = new ArrayList<>();

    public List<SmartDevice> getSmartDevices() {
        List<SmartDevice> list = new ArrayList<>();

        for (Device device: devices) {
            list.addAll(device.getSmartDevices());
        }

        return list;
    }

    public DeviceIterator createIterator() {
        List<SmartDevice> list = getSmartDevices();

        return new ForwardDeviceIterator(list);
    }

    public DeviceIterator createReverseIterator() {
        List<SmartDevice> list = getSmartDevices();

        return new ReverseDeviceIterator(list);
    }
}
