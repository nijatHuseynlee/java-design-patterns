package com.nijat.designpatternstasks.combined.task18.facade;

import com.nijat.designpatternstasks.combined.task18.composite.DeviceGroup;
import com.nijat.designpatternstasks.combined.task18.factory.Light;
import com.nijat.designpatternstasks.combined.task18.factory.SecurityCamera;
import com.nijat.designpatternstasks.combined.task18.factory.SmartDevice;
import com.nijat.designpatternstasks.combined.task18.factory.Thermostat;
import com.nijat.designpatternstasks.combined.task18.singleton.SmartHomeHub;

import java.util.ArrayList;
import java.util.List;

public class SceneController {
    private SmartHomeHub hub;

    private List<Light> lightList = new ArrayList<>();
    private List<Thermostat> thermostatList = new ArrayList<>();
    private List<SecurityCamera> securityCameraList = new ArrayList<>();

    public SceneController(SmartHomeHub hub) {
        this.hub = hub;
        List<SmartDevice> devices = hub.getHome().getSmartDevices();

        for(SmartDevice device: devices) {
            if(device instanceof Light) {
                lightList.add((Light) device);
            } else if (device instanceof Thermostat) {
                thermostatList.add((Thermostat) device);
            } else if (device instanceof SecurityCamera) {
                securityCameraList.add((SecurityCamera) device);
            } else {
                throw new IllegalArgumentException("Illegal Smart Device" + device.getClass().getName());
            }
        }
    }

    public void activateGoodnightMode() {
        for(Light light: lightList) {
            light.turnOff();
        }

        for (Thermostat thermostat: thermostatList) {
            thermostat.setTemperature(18);
        }

        for (SecurityCamera securityCamera: securityCameraList) {
            securityCamera.turnOn();
            securityCamera.startRecording();
        }
    }

    public void awayMode() {
        for(Light light: lightList) {
            light.turnOff();
        }

        for (Thermostat thermostat: thermostatList) {
            thermostat.turnOff();
        }

        for (SecurityCamera securityCamera: securityCameraList) {
            securityCamera.turnOn();
            securityCamera.startRecording();
        }
    }

    public void movieMode() {
        for(Light light: lightList) {
            light.turnOn();
            light.setBrightness(20);
        }

        for (Thermostat thermostat: thermostatList) {
            thermostat.turnOn();
            thermostat.setTemperature(22);
        }
    }
}
