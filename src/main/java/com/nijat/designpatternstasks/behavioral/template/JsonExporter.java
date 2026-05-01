package com.nijat.designpatternstasks.behavioral.template;

import java.util.List;
import java.util.stream.Collectors;

public class JsonExporter extends DataExporter {
    @Override
    protected String transform(List<Record> records) {
        return records.stream()
                .map(this::toJsonObject)
                .collect(Collectors.joining(",\n", "[\n", "\n]"));
    }

    @Override
    protected void writeOutput(String output) {
        System.out.println("[JSON] Writing employees.json...");
        System.out.println(output);
    }

    private String toJsonObject(Record r) {
        return String.format(
                "  { \"id\": \"%s\", \"name\": \"%s\", \"email\": \"%s\", \"department\": \"%s\" }",
                escape(r.getId()),
                escape(r.getName()),
                escape(r.getEmail()),
                escape(r.getDepartment())
        );
    }

    private String escape(String s) {
        if (s == null) return "";
        return s
                .replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\t", "\\t");
    }
}
