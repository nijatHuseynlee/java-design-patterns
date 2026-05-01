package com.nijat.designpatternstasks.behavioral.template;

public class MainApp {
    public static void main(String[] args) {
        //create records and add to Recorder
        Record alice = new Record("1", "Alice", "alice@company.com", "Engineering");
        Record bob = new Record("2", "Bob", "bob@company.com", "Design");
        Record carol = new Record("3", "Carol", "carol@company.com", "Marketing");

        Recorder.addRecord(alice);
        Recorder.addRecord(bob);
        Recorder.addRecord(carol);

        System.out.println("=== CSV Export ===");
        DataExporter csvExporter = new CsvExporter();
        csvExporter.export();

        System.out.println();
        System.out.println("=== JSON Export ===");
        DataExporter jsonExporter = new JsonExporter();
        jsonExporter.export();

        System.out.println();
        System.out.println("=== XML Export ===");
        DataExporter xmlExporter = new XmlExporter();
        xmlExporter.export();

    }
}
