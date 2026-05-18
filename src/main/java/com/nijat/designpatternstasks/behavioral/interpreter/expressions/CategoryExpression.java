package com.nijat.designpatternstasks.behavioral.interpreter.expressions;

import com.nijat.designpatternstasks.behavioral.interpreter.Expression;
import com.nijat.designpatternstasks.behavioral.interpreter.Product;

public class CategoryExpression implements Expression {
    private String category;

    public CategoryExpression(String category) {
        this.category = category;
    }

    @Override
    public boolean interpret(Product product) {
        return product.getCategory().equalsIgnoreCase(category);
    }

    @Override
    public String toString() {
        return "CategoryExpression("+ category + ")";
    }
}
