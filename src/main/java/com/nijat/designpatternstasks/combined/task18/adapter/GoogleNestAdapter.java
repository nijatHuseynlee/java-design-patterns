package com.nijat.designpatternstasks.combined.task18.adapter;

import com.nijat.designpatternstasks.combined.task18.adapter.packages.GoogleNestThermostat;
import com.nijat.designpatternstasks.combined.task18.factory.Thermostat;

public class GoogleNestAdapter extends Thermostat {
    private final GoogleNestThermostat thermostat;

    public GoogleNestAdapter(GoogleNestThermostat thermostat, String name) {
        super(name);
        this.thermostat = thermostat;
    }

    @Override
    public void turnOn() {
        thermostat.activate();
        System.out.println("[" + name + "] turned ON");
    }

    @Override
    public void turnOff() {
        thermostat.deactivate();
        System.out.println("[" + name + "] turned OFF");
    }

    @Override
    public boolean getStatus() {
        return thermostat.getCurrentStatus();
    }

    @Override
    public double getTemprature() {
        return thermostat.getCurrentTemperature();
    }

    @Override
    public void setTemperature(double temprature) {
        thermostat.setTargetTemperature(temprature);
    }
}
