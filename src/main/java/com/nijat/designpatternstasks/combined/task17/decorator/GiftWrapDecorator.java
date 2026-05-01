package com.nijat.designpatternstasks.combined.task17.decorator;

import com.nijat.designpatternstasks.combined.task17.builder.Order;

import java.math.BigDecimal;

public class GiftWrapDecorator extends BaseOrderDecorator {
    public GiftWrapDecorator(OrderComponent orderComponent) {
        super(orderComponent);
    }

    @Override
    public BigDecimal calculateTotal() {
        return orderComponent.calculateTotal().add(new BigDecimal("5.99"));
    }

    @Override
    public String getDescription() {
        return  "[Gift Wrapped]" + orderComponent.getDescription() + " | \"Happy Birthday!\"";
    }
}
