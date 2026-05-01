package com.nijat.designpatternstasks.structural.decorator;

public class VanillaDecorator extends CoffeeDecorator {
    public VanillaDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public Float cost() {
        return coffee.cost() + 0.15f;
    }

    @Override
    public String description() {
        return coffee.description() + ", Vanilla";
    }
}
