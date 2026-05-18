package com.nijat.designpatternstasks.behavioral.interpreter.expressions;

import com.nijat.designpatternstasks.behavioral.interpreter.Expression;
import com.nijat.designpatternstasks.behavioral.interpreter.Product;

public class MaxPriceExpression implements Expression {
    private double maxPrice;

    public MaxPriceExpression(double maxPrice) {
        this.maxPrice = maxPrice;
    }

    @Override
    public boolean interpret(Product product) {
        return product.getPrice() <= maxPrice;
    }

    @Override
    public String toString() {
        return String.format("MaxPriceExpression(%.2f)", maxPrice);
    }
}
