package com.nijat.designpatternstasks.combined.task17.strategy;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class WeightBasedShipping implements Shipping {
    private final Double orderWeight;

    public WeightBasedShipping(Double orderWeight) {
        this.orderWeight = orderWeight;
    }

    @Override
    public BigDecimal calculateShippingPrice() {
        return new BigDecimal(orderWeight * 0.5).setScale(2, RoundingMode.HALF_UP);
    }
}
