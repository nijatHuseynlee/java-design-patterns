package com.nijat.designpatternstasks.structural.facade;

public class Lights {
    public void on() {
        System.out.println("Lights turning on");
    }

    public void off() {
        System.out.println("Lights turning off");
    }

    public void dim(int dim) {
        System.out.println("Lights dimming to " + dim + "%");
    }
}
