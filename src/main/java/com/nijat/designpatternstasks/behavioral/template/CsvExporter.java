package com.nijat.designpatternstasks.behavioral.template;

import java.util.List;
import java.util.stream.Collectors;

public class CsvExporter extends DataExporter {
    @Override
    protected String transform(List<Record> records) {
        return records.stream()
                .map(r -> r.getId() + "," + r.getName() + "," + r.getEmail() + "," + r.getDepartment())
                .collect(Collectors.joining("\n", "id,name,email,department\n", ""));
    }

    @Override
    protected void writeOutput(String output) {
        System.out.println("[CSV] Writing employees.csv...");
        System.out.println(output);
    }
}
