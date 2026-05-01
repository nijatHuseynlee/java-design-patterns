package com.nijat.designpatternstasks.behavioral.visitor;

import java.math.BigDecimal;

public interface Product {
    public String getName();
    public BigDecimal getPrice();
    public void accept(ProductVisitor visitor);
}
