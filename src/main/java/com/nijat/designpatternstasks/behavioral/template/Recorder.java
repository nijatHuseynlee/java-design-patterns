package com.nijat.designpatternstasks.behavioral.template;

import java.util.ArrayList;
import java.util.List;

public class Recorder {
    private final static List<Record> records = new ArrayList<>();

    public static List<Record> fetchAll() {
        return records;
    }

    public static void addRecord(Record record) {
        records.add(record);
    }

    public static void clearRecords() {
        records.clear();
    }
}
