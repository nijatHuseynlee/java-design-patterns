package com.nijat.designpatternstasks.behavioral.strategy;

public class FixedAmountDiscountStrategy implements Discount {
    private final Double discountAmount;

    public FixedAmountDiscountStrategy(Double discountAmount) {
        if(discountAmount < 0) {
            throw new IllegalArgumentException("Invalid discount amount: " + discountAmount);
        }
        this.discountAmount = discountAmount;
    }

    @Override
    public Double setDiscount(Double total) {
        if(discountAmount > total) {
            throw new IllegalArgumentException("Invalid discount amount: " + discountAmount);
        }

        return total - discountAmount;
    }
}
