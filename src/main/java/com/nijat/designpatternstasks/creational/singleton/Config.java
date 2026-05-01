package com.nijat.designpatternstasks.creational.singleton;

public class Config {
    private static Config INSTANCE;

    private String databaseURL;

    private Config() {
        System.out.println("Config initialized");
    }

//    public synchronized static Config getInstance() {
//        if(INSTANCE == null) {
//            INSTANCE = new Config();
//        }
//
//        return INSTANCE;
//    }

    public static Config getInstance() {
        if (INSTANCE == null) {              // First check (no lock)
            synchronized (Config.class) {     // Lock only if null
                if (INSTANCE == null) {       // Second check (with lock)
                    INSTANCE = new Config();
                }
            }
        }
        return INSTANCE;  // Most calls skip synchronization
    }


    public String getDatabaseURL() {
        return databaseURL;
    }

    public void setDatabaseURL(String databaseURL) {
        this.databaseURL = databaseURL;
    }
}
