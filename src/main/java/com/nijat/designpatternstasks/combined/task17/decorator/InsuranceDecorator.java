package com.nijat.designpatternstasks.combined.task17.decorator;

import com.nijat.designpatternstasks.combined.task17.builder.Order;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class InsuranceDecorator extends BaseOrderDecorator {
    public InsuranceDecorator(OrderComponent orderComponent) {
        super(orderComponent);
    }

    @Override
    public BigDecimal calculateTotal() {
        return orderComponent.calculateTotal()
                .multiply(new BigDecimal("1.02")) //2%
                .setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public String getDescription() {
        return  "[Insured]" + orderComponent.getDescription();
    }
}
