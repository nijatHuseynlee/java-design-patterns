package com.nijat.designpatternstasks.structural.facade;

public class Amplifier {
    public void on() {
        System.out.println("Amplifier turning on");
    }

    public void off() {
        System.out.println("Amplifier turning off");
    }

    public void setDvd() {
        System.out.println("Amplifier setting DVD input");
    }
    public void  setVolume(int level) {
        System.out.println("Amplifier volume set to " + level);
    }
    public void setSurroundSound() {
        System.out.println("Amplifier setting surround sound");
    }
}
