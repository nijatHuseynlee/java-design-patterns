package com.nijat.designpatternstasks.behavioral.template;

import java.util.List;
import java.util.stream.Collectors;

public class XmlExporter extends DataExporter {
    @Override
    protected void validate(List<Record> records) {
        System.out.println("[XML] Validating records...");
        if(records.isEmpty()) {
            throw new IllegalStateException("No records found");
        }
    }

    @Override
    protected String transform(List<Record> records) {
        return toXml(records);
    }

    @Override
    protected void writeOutput(String output) {
        System.out.println("[XML] Writing employees.xml...");
        System.out.println(output);
    }

    private String toXml(List<Record> records) {
        StringBuilder sb = new StringBuilder();
        sb.append("<employees>\n");

        for (Record r : records) {
            sb.append("  <employee id=\"")
                    .append(escape(r.getId()))
                    .append("\">\n");

            sb.append("    <name>")
                    .append(escape(r.getName()))
                    .append("</name>\n");

            sb.append("    <email>")
                    .append(escape(r.getEmail()))
                    .append("</email>\n");

            sb.append("    <department>")
                    .append(escape(r.getDepartment()))
                    .append("</department>\n");

            sb.append("  </employee>\n");
        }

        sb.append("</employees>");
        return sb.toString();
    }

    private static String escape(String s) {
        if (s == null) return "";
        return s
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&apos;");
    }
}
