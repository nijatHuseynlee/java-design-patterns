package com.nijat.designpatternstasks.structural.facade;

public class DVDPlayer {
    public void on() {
        System.out.println("DVD Player turning on");
    }

    public void off() {
        System.out.println("DVD Player turning off");
    }

    public void play(String movie) {
        System.out.println("DVD Player playing movie: " + movie);
    }

    public void stop() {
        System.out.println("DVD Player stopping");
    }

    public void eject() {
        System.out.println("DVD Player ejecting disc");
    }
}
