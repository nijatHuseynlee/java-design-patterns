package com.nijat.designpatternstasks.combined.task17.decorator;

import java.math.BigDecimal;

public class ExpressDecorator extends BaseOrderDecorator {
    public ExpressDecorator(OrderComponent orderComponent) {
        super(orderComponent);
    }

    @Override
    public BigDecimal calculateTotal() {
        return orderComponent.calculateTotal().add(new BigDecimal("15.00 "));
    }

    @Override
    public String getDescription() {
        return  "[Express]" + orderComponent.getDescription();
    }
}
