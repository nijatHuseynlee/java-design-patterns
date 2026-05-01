package com.nijat.designpatternstasks.combined.task18.factory;

public class Light extends SmartDevice {
    private double brightness;

    public Light(String name) {
        super(name);
        brightness = 50; //default brightness
    }

    public void setBrightness(double brightness) {
        if(brightness < 0 || brightness > 100) {
            throw new IllegalArgumentException("Invalid brightness value");
        }

        this.brightness = brightness;
    }

    public double getBrightness() {
        return brightness;
    }
}
