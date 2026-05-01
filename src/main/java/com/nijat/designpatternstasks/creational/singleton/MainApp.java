package com.nijat.designpatternstasks.creational.singleton;

public class MainApp {
    public static void main(String[] args) {
        Config config1 = Config.getInstance();
        Config config2 = Config.getInstance();
        Config config3 = Config.getInstance();

        System.out.println();

        //check instances are same
        System.out.println("Are instances same: " + ((config1 == config2) && (config1 == config3)));

        System.out.println();

        //set databaseURL
        config1.setDatabaseURL("mysql://localhost");

        System.out.println("Datebase URL from config1: " + config1.getDatabaseURL());
        System.out.println("Datebase URL from config2: " + config2.getDatabaseURL());
        System.out.println("Datebase URL from config3: " + config3.getDatabaseURL());
    }
}
