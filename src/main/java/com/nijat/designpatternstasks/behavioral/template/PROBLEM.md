# Task 26: Data Export Pipeline

## Problem Statement

You are building a **data export system** that exports application data to different formats: CSV, JSON, and XML. Every export follows the same sequence of steps — connect to the data source, fetch records, transform them into the target format, and write the output file. The steps are always in the same order, but the details of each step differ per format.

## The Problem

```java
public class CsvExporter {
    public void export() {
        // 1. Connect
        System.out.println("Connecting to database...");
        // 2. Fetch
        List<Map<String, String>> records = fetchFromDatabase();
        // 3. Transform
        StringBuilder csv = new StringBuilder("id,name,email\n");
        for (var row : records) {
            csv.append(row.get("id")).append(",")
               .append(row.get("name")).append(",")
               .append(row.get("email")).append("\n");
        }
        // 4. Write
        System.out.println("Writing export.csv...");
        System.out.println(csv);
    }
}

public class JsonExporter {
    public void export() {
        // Same connect + fetch duplicated
        System.out.println("Connecting to database...");
        List<Map<String, String>> records = fetchFromDatabase();
        // Different transform
        // Same write structure — duplicated again
    }
}
// XmlExporter — more of the same duplication
```

**Problems:**
- The export skeleton (connect → fetch → transform → write → cleanup) is duplicated in every class
- A change to the shared steps (e.g. adding a logging step) requires touching every class
- No way to enforce that all exporters follow the same sequence

## Requirements

### 1. `DataExporter` (abstract class — the template):

```java
public abstract class DataExporter {

    // Template method — defines the fixed skeleton, cannot be overridden
    public final void export() {
        connect();
        List<Record> records = fetchData();
        String output = transform(records);
        writeOutput(output);
        cleanup();
    }

    protected void connect() {
        System.out.println("[DATA SOURCE] Connecting to database...");
    }

    protected abstract List<Record> fetchData();
    protected abstract String transform(List<Record> records);
    protected abstract void writeOutput(String output);

    protected void cleanup() {
        System.out.println("[DATA SOURCE] Connection closed.");
    }
}
```

### 2. `Record` (simple data class):

```java
public class Record {
    private final String id;
    private final String name;
    private final String email;
    private final String department;
    // constructor + getters
}
```

### 3. Concrete exporters:

| Class | `fetchData()` | `transform()` | `writeOutput()` |
|---|---|---|---|
| `CsvExporter` | returns sample records | formats as CSV rows | prints `[CSV] Writing employees.csv` + content |
| `JsonExporter` | returns sample records | formats as JSON array | prints `[JSON] Writing employees.json` + content |
| `XmlExporter` | returns sample records | formats as XML elements | prints `[XML] Writing employees.xml` + content |

### 4. Hook method (optional override):

Add a `validate()` hook that runs between `fetchData()` and `transform()`. Default implementation does nothing. `XmlExporter` overrides it to check that the record list is not empty.

```java
// In DataExporter:
protected void validate(List<Record> records) { } // hook — empty by default

// Updated template:
public final void export() {
    connect();
    List<Record> records = fetchData();
    validate(records);   // hook
    String output = transform(records);
    writeOutput(output);
    cleanup();
}
```

## Expected Output

```
=== CSV Export ===
[DATA SOURCE] Connecting to database...
[DATA SOURCE] Fetched 3 records.
[CSV] Writing employees.csv...
id,name,email,department
1,Alice,alice@company.com,Engineering
2,Bob,bob@company.com,Design
3,Carol,carol@company.com,Marketing
[DATA SOURCE] Connection closed.

=== JSON Export ===
[DATA SOURCE] Connecting to database...
[DATA SOURCE] Fetched 3 records.
[JSON] Writing employees.json...
[
  { "id": "1", "name": "Alice", "email": "alice@company.com", "department": "Engineering" },
  { "id": "2", "name": "Bob", "email": "bob@company.com", "department": "Design" },
  { "id": "3", "name": "Carol", "email": "carol@company.com", "department": "Marketing" }
]
[DATA SOURCE] Connection closed.

=== XML Export ===
[DATA SOURCE] Connecting to database...
[DATA SOURCE] Fetched 3 records.
[XML] Validating records...
[XML] Writing employees.xml...
<employees>
  <employee id="1">
    <name>Alice</name>
    <email>alice@company.com</email>
    <department>Engineering</department>
  </employee>
  <employee id="2">
    <name>Bob</name>
    <email>bob@company.com</email>
    <department>Design</department>
  </employee>
  <employee id="3">
    <name>Carol</name>
    <email>carol@company.com</email>
    <department>Marketing</department>
  </employee>
</employees>
[DATA SOURCE] Connection closed.
```

## Success Criteria

- `export()` is `final` — subclasses cannot reorder or skip steps
- `connect()` and `cleanup()` are shared in the abstract class — not duplicated in subclasses
- `fetchData()`, `transform()`, and `writeOutput()` are `abstract` — every subclass must implement them
- `validate()` is a hook — default does nothing, `XmlExporter` overrides it
- `MainApp` runs all three exporters using the `DataExporter` type (not the concrete types)

Identify the pattern and implement it!
