package com.nijat.designpatternstasks.behavioral.state;

public class ProcessingState implements OrderState {
    @Override
    public void pay(Order order) {
        System.out.println("❌ [" + order.getOrderId() + "] Cannot pay: order is already " + getOrderStatus());
    }

    @Override
    public void ship(Order order) {
        order.setState(new ShippedState());
        System.out.println("[" + order.getOrderId() + "] Order shipped       " + getOrderStatus() + " → " + OrderStatus.SHIPPED);
    }

    @Override
    public void deliver(Order order) {
        System.out.println("❌ [" + order.getOrderId() + "] Cannot delivery: order is " + getOrderStatus());
    }

    @Override
    public void cancel(Order order) {
        order.setState(new CancelledState());
        System.out.println("[" + order.getOrderId() + "] Order cancelled       " + getOrderStatus() + " → " + OrderStatus.CANCELED);
    }

    @Override
    public void refund(Order order) {
        System.out.println("❌ [" + order.getOrderId() + "] Cannot refund: order is " + getOrderStatus());
    }

    @Override
    public OrderStatus getOrderStatus() {
        return OrderStatus.PROCESSING;
    }
}
