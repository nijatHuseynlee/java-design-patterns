package com.nijat.designpatternstasks.structural.facade;

public class MainApp {
    public static void main(String[] args) {
        Projector projector = new Projector();
        DVDPlayer dvdPlayer = new DVDPlayer();
        Amplifier amplifier = new Amplifier();
        Lights lights = new Lights();
        Screen screen = new Screen();
        PopcornMaker popcornMaker = new PopcornMaker();

        HomeTheater homeTheater = new HomeTheater(amplifier, dvdPlayer, lights, popcornMaker, projector, screen);

        homeTheater.watchMovie("Inception");

        System.out.println();

        homeTheater.endMovie();
    }
}
