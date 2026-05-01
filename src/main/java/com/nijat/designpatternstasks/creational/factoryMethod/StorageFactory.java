package com.nijat.designpatternstasks.creational.factoryMethod;

public class StorageFactory {
    public static StorageProvider createStorage(String type) {
        return switch (type.toLowerCase()) {
            case "aws" -> new AwsStorageProvider();
            case "google" -> new GoogleCloudeStorageProvider();
            case "azure" -> new AzureBlobStorageProvider();
            default -> throw new IllegalArgumentException("Invalid Storage");
        };
    }
}
