package com.nijat.designpatternstasks.combined.task18.factory;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public abstract class SmartDevice implements Device {
    protected String name;
    protected boolean status = false;

    public SmartDevice(String name) {
        this.name = name;
    }

    @Override
    public void turnOn() {
        System.out.println("[" + name + "] turned ON");
        status = true;
    }

    @Override
    public void turnOff() {
        System.out.println("[" + name + "] turned OFF");
        status = false;
    }

    @Override
    public boolean getStatus() {
        return status;
    }

    @Override
    public List<SmartDevice> getSmartDevices() {
        List<SmartDevice> list = new ArrayList<>();

        list.add(this);

        return list;
    }

    public String getName() {
        return name;
    }
}