package com.nijat.designpatternstasks.behavioral.state;

public interface OrderState {
    public void pay(Order order);
    public void ship(Order order);
    public void deliver(Order order);
    public void cancel(Order order);
    public void refund(Order order);
    public OrderStatus getOrderStatus();
}
