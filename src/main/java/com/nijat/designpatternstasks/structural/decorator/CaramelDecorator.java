package com.nijat.designpatternstasks.structural.decorator;

public class CaramelDecorator extends CoffeeDecorator {
    public CaramelDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public Float cost() {
        return coffee.cost() + 0.25f;
    }

    @Override
    public String description() {
        return coffee.description() + ", Caramel";
    }
}
