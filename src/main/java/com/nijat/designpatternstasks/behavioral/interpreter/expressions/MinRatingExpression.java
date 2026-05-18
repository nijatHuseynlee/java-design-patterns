package com.nijat.designpatternstasks.behavioral.interpreter.expressions;

import com.nijat.designpatternstasks.behavioral.interpreter.Expression;
import com.nijat.designpatternstasks.behavioral.interpreter.Product;

public class MinRatingExpression implements Expression {
    private double minRating;

    public MinRatingExpression(double minRating) {
        this.minRating = minRating;
    }

    @Override
    public boolean interpret(Product product) {
        return product.getRating() >= minRating;
    }

    @Override
    public String toString() {
        return String.format("MinRatingExpression(%.1f)", minRating);
    }
}
