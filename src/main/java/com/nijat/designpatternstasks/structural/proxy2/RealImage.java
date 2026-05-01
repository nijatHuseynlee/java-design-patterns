package com.nijat.designpatternstasks.structural.proxy2;

public class RealImage implements Image {
    private String filename;

    public RealImage(String filename) {
        this.filename = filename;
        loadFromDisk();  // Expensive operation!
    }

    private void loadFromDisk() {
        System.out.println("Loading " + filename + " from disk...");
        // Simulate expensive operation
        try {
            Thread.sleep(2000);  // 2 seconds
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println(filename + " loaded!");
    }

    public void display() {
        System.out.println("Displaying " + filename);
    }
}
