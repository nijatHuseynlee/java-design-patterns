package com.nijat.designpatternstasks.creational.factoryMethod;

public class MainApp {
    public static void main(String[] args) {
        ExportService exportService = new ExportService("aws");
        exportService.exportReportData();

        ExportService exportService2 = new ExportService("google");
        exportService2.exportReportData();

        ExportService exportService3 = new ExportService("azure");
        exportService3.exportReportData();
    }
}
