package com.nijat.designpatternstasks.combined.task17.builder;

public class OrderCustomer {
    private final String name;
    private final String email;

    public OrderCustomer(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return "OrderCustomer{" +
                "name='" + name + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
