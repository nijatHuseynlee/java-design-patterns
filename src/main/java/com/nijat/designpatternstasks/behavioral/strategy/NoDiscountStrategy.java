package com.nijat.designpatternstasks.behavioral.strategy;

public class NoDiscountStrategy implements Discount {
    @Override
    public Double setDiscount(Double total) {
        return total;
    }
}
