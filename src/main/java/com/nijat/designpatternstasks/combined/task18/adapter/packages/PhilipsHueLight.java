package com.nijat.designpatternstasks.combined.task18.adapter.packages;

public class PhilipsHueLight {
    private boolean isOn;
    private double brightnessLevel;

    public void switchOn() {
        this.isOn = true;
    }

    public void switchOff() {
        this.isOn = false;
    }

    public boolean isOn() {
        return isOn;
    }

    public void setBrightnessLevel(double level) {
        brightnessLevel = level;
    }

    public double getBrightnessLevel() {
        return brightnessLevel;
    }
}
