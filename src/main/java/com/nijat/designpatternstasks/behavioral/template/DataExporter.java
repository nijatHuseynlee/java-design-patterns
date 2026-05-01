package com.nijat.designpatternstasks.behavioral.template;

import java.util.ArrayList;
import java.util.List;

public abstract class DataExporter {
    // Template method — defines the fixed skeleton, cannot be overridden
    public final void export() {
        connect();
        List<Record> records = fetchData();
        validate(records);
        String output = transform(records);
        writeOutput(output);
        cleanup();
    }

    protected void connect() {
        System.out.println("[DATA SOURCE] Connecting to database...");
    }

    protected  List<Record> fetchData() {
        List<Record> records = Recorder.fetchAll();
        int size = records.size();
        System.out.println("[DATA SOURCE] Fetched " + size + " records.");

        return records;
    }

    protected  void validate(List<Record> records) {
    }

    protected abstract String transform(List<Record> records);
    protected abstract void writeOutput(String output);

    protected void cleanup() {
        System.out.println("[DATA SOURCE] Connection closed.");
    }
}
