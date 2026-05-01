package com.nijat.designpatternstasks.combined.task18.adapter;

import com.nijat.designpatternstasks.combined.task18.adapter.packages.PhilipsHueLight;
import com.nijat.designpatternstasks.combined.task18.factory.Light;

public class PhilipsHueAdapter extends Light {
    private final PhilipsHueLight hueLight;

    public PhilipsHueAdapter(PhilipsHueLight light, String name) {
        super(name);
        this.hueLight = light;
    }

    @Override
    public void turnOn() {
        hueLight.switchOn();
        System.out.println("[" + name + "] turned ON");
    }

    @Override
    public void turnOff() {
        hueLight.switchOff();
        System.out.println("[" + name + "] turned OFF");
    }

    @Override
    public boolean getStatus() {
        return hueLight.isOn();
    }

    @Override
    public void setBrightness(double brightness) {
        hueLight.setBrightnessLevel(brightness * 255 / 100);
    }

    @Override
    public double getBrightness() {
        return hueLight.getBrightnessLevel() * 100 / 255;
    }
}
