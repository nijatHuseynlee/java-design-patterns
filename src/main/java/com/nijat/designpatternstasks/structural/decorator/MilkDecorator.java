package com.nijat.designpatternstasks.structural.decorator;

public class MilkDecorator extends CoffeeDecorator {
    public MilkDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public Float cost() {
        return coffee.cost() + 0.10f;
    }

    @Override
    public String description() {
        return coffee.description() + ", Milk";
    }
}
