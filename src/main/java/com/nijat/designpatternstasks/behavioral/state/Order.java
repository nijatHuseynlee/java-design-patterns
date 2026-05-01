package com.nijat.designpatternstasks.behavioral.state;

public class Order {
    private OrderState state;
    private final String orderId;

    public Order(String orderId) {
        this.orderId = orderId;
        this.setState(new PendingPaymentState());

        System.out.println("=== Order " + orderId + " Created ===");
        System.out.println("Status: " + state.getOrderStatus());
    }

    public void pay() { state.pay(this); }
    public void ship() { state.ship(this); }
    public void deliver() { state.deliver(this); }
    public void cancel() { state.cancel(this); }
    public void refund() { state.refund(this); }

    public void setState(OrderState state) {
        this.state = state;
    }

    public OrderStatus getOrderStatus() {
        return state.getOrderStatus();
    }

    public String getOrderId() {
        return orderId;
    }
}
