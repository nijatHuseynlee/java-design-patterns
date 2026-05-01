package com.nijat.designpatternstasks.structural.decorator;

public class WhippedCreamDecorator extends CoffeeDecorator {
    public WhippedCreamDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public Float cost() {
        return coffee.cost() + 0.15f;
    }

    @Override
    public String description() {
        return coffee.description() + ", Whipped Cream";
    }
}
