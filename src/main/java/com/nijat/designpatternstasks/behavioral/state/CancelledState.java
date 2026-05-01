package com.nijat.designpatternstasks.behavioral.state;

public class CancelledState implements OrderState {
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
        System.out.println("❌ [" + order.getOrderId() + "] Cannot deliver: order is already " + getOrderStatus());
    }

    @Override
    public void cancel(Order order) {
        System.out.println("❌ [" + order.getOrderId() + "] Cannot cancel: order is already " + getOrderStatus());
    }

    @Override
    public void refund(Order order) {
        System.out.println("❌ [" + order.getOrderId() + "] Cannot refund: order is already " + getOrderStatus());
    }

    @Override
    public OrderStatus getOrderStatus() {
        return OrderStatus.CANCELED;
    }
}
