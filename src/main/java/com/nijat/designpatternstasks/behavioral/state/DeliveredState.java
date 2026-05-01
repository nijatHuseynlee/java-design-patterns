package com.nijat.designpatternstasks.behavioral.state;

public class DeliveredState implements OrderState {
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
        order.setState(new RefundedState());
        System.out.println("[" + order.getOrderId() + "] Order refunded       " + getOrderStatus() + " → " + OrderStatus.REFUNDED);
    }

    @Override
    public OrderStatus getOrderStatus() {
        return OrderStatus.DELIVERED;
    }
}
