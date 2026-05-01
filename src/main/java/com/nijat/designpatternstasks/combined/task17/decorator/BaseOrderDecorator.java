package com.nijat.designpatternstasks.combined.task17.decorator;

import com.nijat.designpatternstasks.combined.task17.builder.Order;

import java.math.BigDecimal;

public abstract class BaseOrderDecorator implements OrderComponent {
    protected OrderComponent orderComponent;

    public BaseOrderDecorator(OrderComponent orderComponent) {
        this.orderComponent = orderComponent;
    }

    @Override
    public Order getOrder() {
        return orderComponent.getOrder();
    }

    public abstract BigDecimal calculateTotal();

    public abstract String getDescription();
}
