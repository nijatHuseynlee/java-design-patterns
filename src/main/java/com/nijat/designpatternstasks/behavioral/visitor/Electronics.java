package com.nijat.designpatternstasks.behavioral.visitor;

import java.math.BigDecimal;

public class Electronics  implements Product {
    private String name;
    private BigDecimal price;

    public Electronics(String name, BigDecimal price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    @Override
    public void accept(ProductVisitor visitor) {
        visitor.visit(this);
    }
}
