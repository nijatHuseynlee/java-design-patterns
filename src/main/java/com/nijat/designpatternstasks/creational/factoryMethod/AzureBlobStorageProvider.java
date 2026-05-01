package com.nijat.designpatternstasks.creational.factoryMethod;

public class AzureBlobStorageProvider implements StorageProvider {
    @Override
    public void export() {
        System.out.println("Exported data by Azure Blob Storage");
    }
}
