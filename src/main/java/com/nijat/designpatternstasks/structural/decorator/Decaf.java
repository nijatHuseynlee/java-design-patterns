package com.nijat.designpatternstasks.structural.decorator;

public class Decaf implements Coffee {
    @Override
    public Float cost() {
        return 1.05f;
    }

    @Override
    public String description() {
        return "Decaf Coffee";
    }
}
