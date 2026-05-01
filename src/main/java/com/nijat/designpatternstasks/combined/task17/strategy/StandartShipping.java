package com.nijat.designpatternstasks.combined.task17.strategy;

import java.math.BigDecimal;

public class StandartShipping implements Shipping {
    @Override
    public BigDecimal calculateShippingPrice() {
        return new BigDecimal("5.99");
    }
}
