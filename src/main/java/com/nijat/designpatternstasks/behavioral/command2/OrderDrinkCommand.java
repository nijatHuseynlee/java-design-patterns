package com.nijat.designpatternstasks.behavioral.command2;

public class OrderDrinkCommand implements Command {
    private final Bar bar;
    private final String drink;

    public OrderDrinkCommand(Bar bar, String drink) {
        this.bar = bar;
        this.drink = drink;
    }

    @Override
    public void execute() {
        bar.prepareDrink(drink);
    }

    @Override
    public void undo() {
        bar.cancelDrink(drink);
    }

    @Override
    public String getDescription() {
        return "OrderDrinkCommand  → " + drink;
    }
}
