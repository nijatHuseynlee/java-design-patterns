package com.nijat.designpatternstasks.combined.task18.adapter.packages;

public class GoogleNestThermostat {
    private boolean active;
    private double temperature;

    public void activate() {
        active = true;
    }

    public void deactivate() {
        active = false;
    }

    public boolean getCurrentStatus() {
        return active;
    }

    public void setTargetTemperature(double temp) {
        this.temperature = temp;
    }

    public double getCurrentTemperature() {
        return temperature;
    }
}
