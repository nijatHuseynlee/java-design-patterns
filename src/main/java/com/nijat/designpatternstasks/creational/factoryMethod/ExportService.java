package com.nijat.designpatternstasks.creational.factoryMethod;

public class ExportService {
    private StorageProvider storageProvider;

    public ExportService(String storageType) {
        this.storageProvider = StorageFactory.createStorage(storageType);
    }

    public void exportReportData()
    {
        this.storageProvider.export();
    }
}
