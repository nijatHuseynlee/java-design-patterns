package com.nijat.designpatternstasks.behavioral.state;

public class MainApp {
    public static void main(String[] args) {
        Order order = new Order("ORD-1001");

        System.out.println();

        order.pay();
        order.ship();
        order.ship();
        order.deliver();
        order.refund();
        order.refund();

        System.out.println();

        Order order2 = new Order("ORD-1002");
        order2.pay();
        order2.cancel();
        order2.ship();
        order2.refund();
    }
}
