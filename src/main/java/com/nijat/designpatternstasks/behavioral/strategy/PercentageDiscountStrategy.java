package com.nijat.designpatternstasks.behavioral.strategy;

public class PercentageDiscountStrategy implements Discount {
    private final Double percent;

    public PercentageDiscountStrategy(Double percent) {
        if(percent < 0  || percent > 100) {
            throw new IllegalArgumentException("Invalid percent: " + percent);
        }
        this.percent = percent;
    }

    @Override
    public Double setDiscount(Double total) {
        return total * (100 - percent) / 100;
    }
}
