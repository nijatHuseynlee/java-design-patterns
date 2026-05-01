package com.nijat.designpatternstasks.behavioral.state;

public class ShippedState implements OrderState {
    @Override
    public void pay(Order order) {
        System.out.println("❌ [" + order.getOrderId() + "] Cannot pay: order is already " + getOrderStatus());
    }

    @Override
    public void ship(Order order) {
        System.out.println("❌ [" + order.getOrderId() + "] Cannot ship: order is already " + getOrderStatus());
    }

    @Override
    public void deliver(Order order) {
        order.setState(new DeliveredState());
        System.out.println("[" + order.getOrderId() + "] Order delivered       " + getOrderStatus() + " → " + OrderStatus.DELIVERED);
    }

    @Override
    public void cancel(Order order) {
        System.out.println("❌ [" + order.getOrderId() + "] Cannot cancel: order is already " + getOrderStatus());
    }

    @Override
    public void refund(Order order) {
        System.out.println("❌ [" + order.getOrderId() + "] Cannot refund: order is " + getOrderStatus());
    }

    @Override
    public OrderStatus getOrderStatus() {
        return OrderStatus.SHIPPED;
    }
}
