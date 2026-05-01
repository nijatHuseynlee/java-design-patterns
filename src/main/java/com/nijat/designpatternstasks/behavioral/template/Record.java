package com.nijat.designpatternstasks.behavioral.template;

public class Record {
    private final String id;
    private final String name;
    private final String email;
    private final String department;


    public Record(String id, String name, String email, String department) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.department = department;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getDepartment() {
        return department;
    }
}
