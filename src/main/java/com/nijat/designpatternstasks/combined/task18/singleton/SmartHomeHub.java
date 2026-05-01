package com.nijat.designpatternstasks.combined.task18.singleton;

import com.nijat.designpatternstasks.combined.task18.composite.DeviceGroup;

public class SmartHomeHub {
    private static SmartHomeHub instance;
    private DeviceGroup home;

    private SmartHomeHub()
    {}

    public static SmartHomeHub getInstance() {
        if(instance == null) {
            synchronized (SmartHomeHub.class) {
                if(instance == null) {
                    instance = new SmartHomeHub();
                }
            }
        }

        return instance;
    }

    public void setHome(DeviceGroup home) {
        this.home = home;
    }

    public DeviceGroup getHome() {
        return home;
    }
}
