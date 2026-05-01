package com.nijat.designpatternstasks.structural.facade;

public class HomeTheater {
    private final Amplifier amplifier;
    private final DVDPlayer dvdPlayer;
    private final Lights lights;
    private final PopcornMaker popcornMaker;
    private final Projector projector;
    private final Screen screen;

    public HomeTheater(
            Amplifier amplifier,
            DVDPlayer dvdPlayer,
            Lights lights,
            PopcornMaker popcornMaker,
            Projector projector,
            Screen screen
    ) {
        this.amplifier = amplifier;
        this.dvdPlayer = dvdPlayer;
        this.lights = lights;
        this.popcornMaker = popcornMaker;
        this.projector = projector;
        this.screen = screen;
    }

    public void watchMovie(String movie) {
        System.out.println("=== Starting Movie: " + movie + " ===");

        // 1. Prepare the room
        lights.dim(10);
        screen.down();

        // 2. Setup projector
        projector.on();
        projector.setInput("DVD");
        projector.wideScreenMode();

        // 3. Setup audio
        amplifier.on();
        amplifier.setDvd();
        amplifier.setSurroundSound();
        amplifier.setVolume(5);

        // 4. Start DVD
        dvdPlayer.on();
        dvdPlayer.play(movie);

        // 5. Make popcorn
        popcornMaker.on();
        popcornMaker.pop();

        System.out.println("=== Movie Started ===");
    }

    public void endMovie() {
        System.out.println("=== Ending Movie ===");

        popcornMaker.off();
        dvdPlayer.stop();
        dvdPlayer.eject();
        dvdPlayer.off();
        amplifier.off();
        projector.off();
        screen.up();
        lights.on();

        System.out.println("=== Movie Ended ===");
    }
}
