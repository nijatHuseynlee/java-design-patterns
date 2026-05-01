package com.nijat.designpatternstasks.behavioral.visitor;

import java.math.BigDecimal;

public class Food implements Product {
    private String name;
    private BigDecimal price;
    private int expiryDays;

    public Food(String name, BigDecimal price,  int expiryDays) {
        this.name = name;
        this.price = price;
        this.expiryDays = expiryDays;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public int getExpiryDays() {
        return expiryDays;
    }

    @Override
    public void accept(ProductVisitor visitor) {
        visitor.visit(this);
    }
}
