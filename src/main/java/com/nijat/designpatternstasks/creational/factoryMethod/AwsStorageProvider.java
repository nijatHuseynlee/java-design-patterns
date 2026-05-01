package com.nijat.designpatternstasks.creational.factoryMethod;

public class AwsStorageProvider implements StorageProvider{

    @Override
    public void export() {
        System.out.println("Exported data by AWS S3");
    }
}
