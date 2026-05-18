package com.nijat.designpatternstasks.behavioral.interpreter.operators;

import com.nijat.designpatternstasks.behavioral.interpreter.Expression;
import com.nijat.designpatternstasks.behavioral.interpreter.Product;

public class AndExpression implements Expression {
    private Expression leftExpression;
    private Expression rightExpression;

    public AndExpression(Expression leftExpression, Expression rightExpression) {
        this.leftExpression = leftExpression;
        this.rightExpression = rightExpression;
    }

    @Override
    public boolean interpret(Product product) {
        return leftExpression.interpret(product) && rightExpression.interpret(product);
    }

    @Override
    public String toString() {
        return "(" + leftExpression + ") AND (" + rightExpression + ")";
    }
}
