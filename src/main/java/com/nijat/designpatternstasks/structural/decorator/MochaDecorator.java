package com.nijat.designpatternstasks.structural.decorator;

public class MochaDecorator extends CoffeeDecorator {
    public MochaDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public Float cost() {
        return coffee.cost() + 0.20f;
    }

    @Override
    public String description() {
        return coffee.description() + ", Mocha";
    }
}
