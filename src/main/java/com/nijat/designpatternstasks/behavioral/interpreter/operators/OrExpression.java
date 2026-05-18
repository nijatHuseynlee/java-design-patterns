package com.nijat.designpatternstasks.behavioral.interpreter.operators;

import com.nijat.designpatternstasks.behavioral.interpreter.Expression;
import com.nijat.designpatternstasks.behavioral.interpreter.Product;

public class OrExpression implements Expression {
    private Expression leftExpression;
    private Expression rightExpression;

    public OrExpression(Expression leftExpression, Expression rightExpression) {
        this.leftExpression = leftExpression;
        this.rightExpression = rightExpression;
    }

    @Override
    public boolean interpret(Product product) {
        return leftExpression.interpret(product) || rightExpression.interpret(product);
    }

    @Override
    public String toString() {
        return "(" + leftExpression + ") OR (" + rightExpression + ")";
    }
}
