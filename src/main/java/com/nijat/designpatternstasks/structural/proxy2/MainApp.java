package com.nijat.designpatternstasks.structural.proxy2;

public class MainApp {
    public static void main(String[] args) {
        Image image1 = new ProxyImage("vacation.jpg");    // Instant! No loading
        Image image2 = new ProxyImage("wedding.jpg");     // Instant! No loading

        System.out.println("Images created (no loading yet)");

        image1.display();  // Triggers loading, then displays
        // Output:
        // Loading vacation.jpg from disk...
        // vacation.jpg loaded!
        // Displaying vacation.jpg

        image1.display();  // Already loaded, just displays
        // Output:
        // Displaying vacation.jpg

        image2.display();  // Triggers loading
        // Output:
        // Loading wedding.jpg from disk...
        // wedding.jpg loaded!
        // Displaying wedding.jpg
    }
}
