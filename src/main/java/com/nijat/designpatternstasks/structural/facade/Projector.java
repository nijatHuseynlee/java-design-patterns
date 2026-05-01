package com.nijat.designpatternstasks.structural.facade;

public class Projector {
    public void on() {
        System.out.println("Projector turning on");
    }

    public void off() {
        System.out.println("Projector turning off");
    }

    public void setInput(String source) {
        System.out.println("Projector setting input to " + source);
    }

    public void wideScreenMode() {
        System.out.println("Projector setting to widescreen mode");
    }
}
