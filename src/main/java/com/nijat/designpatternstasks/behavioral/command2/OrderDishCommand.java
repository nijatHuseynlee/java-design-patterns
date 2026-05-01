package com.nijat.designpatternstasks.behavioral.command2;

public class OrderDishCommand implements Command {
    private final Kitchen kitchen;
    private final String dish;

    public OrderDishCommand(Kitchen kitchen, String dish) {
        this.kitchen = kitchen;
        this.dish = dish;
    }

    @Override
    public void execute() {
        kitchen.prepareDish(dish);
    }

    @Override
    public void undo() {
        kitchen.cancelDish(dish);
    }

    @Override
    public String getDescription() {
        return "OrderDishCommand  → " + dish;
    }
}
