package com.nijat.designpatternstasks.combined.task18.factory;

import java.util.List;

public interface Device {
    public void turnOn();

    public void turnOff();

    public boolean getStatus();

    public List<SmartDevice> getSmartDevices();
}
