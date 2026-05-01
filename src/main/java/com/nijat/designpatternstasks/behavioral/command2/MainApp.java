package com.nijat.designpatternstasks.behavioral.command2;

public class MainApp {
    public static void main(String[] args) {
        System.out.println("=== Restaurant Order System ===");

        Bar bar = new Bar();
        Kitchen kitchen = new Kitchen();

        System.out.println();

        Waiter waiter = new Waiter("TABLE 5");

        OrderDishCommand grilledSalmon = new OrderDishCommand(kitchen, "Grilled Salmon");
        OrderDrinkCommand sparklingWater = new OrderDrinkCommand(bar, "Sparkling Water");
        OrderDishCommand beefSteak = new OrderDishCommand(kitchen, "Beef Steak");
        OrderDrinkCommand redWine = new OrderDrinkCommand(bar, "Red Wine");

        waiter.takeOrder(grilledSalmon);
        waiter.takeOrder(sparklingWater);
        waiter.takeOrder(beefSteak);
        waiter.takeOrder(redWine);

        System.out.println();
        waiter.printOrderSlip();

        System.out.println();
        waiter.cancelLastOrder();

        System.out.println();
        waiter.sendOrders();

        System.out.println();

        Waiter waiter2 = new Waiter("TABLE 7");
        OrderDishCommand margheritaPizza = new OrderDishCommand(kitchen, "Margherita Pizza");
        OrderDrinkCommand orangeJuice = new OrderDrinkCommand(bar, "Orange Juice");

        waiter2.takeOrder(margheritaPizza);
        waiter2.takeOrder(orangeJuice);

        System.out.println();
        waiter2.sendOrders();

        System.out.println();
        HistoryRegistry.printHistory();
    }
}
