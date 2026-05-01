package com.nijat.designpatternstasks.structural.decorator;

public class Espresso implements Coffee {
    @Override
    public Float cost() {
        return 1.99f;
    }

    @Override
    public String description() {
        return "Espresso";
    }
}
