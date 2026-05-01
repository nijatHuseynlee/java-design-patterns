package com.nijat.designpatternstasks.behavioral.state;

public class PendingPaymentState implements OrderState {
    @Override
    public void pay(Order order) {
        order.setState(new ProcessingState());
        System.out.println("[" + order.getOrderId() + "] Payment received      " + getOrderStatus() + " → " + OrderStatus.PROCESSING);
    }

    @Override
    public void ship(Order order) {
        System.out.println("❌ [" + order.getOrderId() + "] Cannot ship: order is " + getOrderStatus());
    }

    @Override
    public void deliver(Order order) {
        System.out.println("❌ [" + order.getOrderId() + "] Cannot deliver: order is " + getOrderStatus());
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
        return OrderStatus.PENDING_PAYMENT;
    }
}
