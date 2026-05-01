package com.nijat.designpatternstasks.structural.decorator;

public class HouseBlend implements Coffee {
    @Override
    public Float cost() {
        return 0.89f;
    }

    @Override
    public String description() {
        return "House Blend Coffee";
    }
}
