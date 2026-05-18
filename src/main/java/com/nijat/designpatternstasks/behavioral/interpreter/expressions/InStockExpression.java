package com.nijat.designpatternstasks.behavioral.interpreter.expressions;

import com.nijat.designpatternstasks.behavioral.interpreter.Expression;
import com.nijat.designpatternstasks.behavioral.interpreter.Product;

public class InStockExpression implements Expression {
    @Override
    public boolean interpret(Product product) {
        return product.isInStock();
    }

    @Override
    public String toString() {
        return "InStockExpression";
    }
}
