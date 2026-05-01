package com.nijat.designpatternstasks.combined.task18.factory;

public class Thermostat extends SmartDevice {
    private double temprature;

    public double getTemprature() {
        return temprature;
    }

    public void setTemperature(double temprature) {
        this.temprature = temprature;
        System.out.println("[" + name + "] set to " + temprature + "°C");
    }

    public Thermostat(String name) {
        super(name);
    }
}
