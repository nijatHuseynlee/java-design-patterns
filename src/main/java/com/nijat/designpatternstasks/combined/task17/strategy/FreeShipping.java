package com.nijat.designpatternstasks.combined.task17.strategy;

import java.math.BigDecimal;

public class FreeShipping implements Shipping {
    @Override
    public BigDecimal calculateShippingPrice() {
        return new BigDecimal(0);
    }
}
