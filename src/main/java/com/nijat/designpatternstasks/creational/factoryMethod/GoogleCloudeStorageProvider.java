package com.nijat.designpatternstasks.creational.factoryMethod;

public class GoogleCloudeStorageProvider implements StorageProvider {
    @Override
    public void export() {
        System.out.println("Exported data by Google Cloude Storage");
    }
}
