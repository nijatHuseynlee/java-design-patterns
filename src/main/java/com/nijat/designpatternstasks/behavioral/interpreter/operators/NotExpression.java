package com.nijat.designpatternstasks.behavioral.interpreter.operators;

import com.nijat.designpatternstasks.behavioral.interpreter.Expression;
import com.nijat.designpatternstasks.behavioral.interpreter.Product;

public class NotExpression implements Expression {
    private Expression expression;

    public NotExpression(Expression expression) {
        this.expression = expression;
    }

    @Override
    public boolean interpret(Product product) {
        return !expression.interpret(product);
    }

    @Override
    public String toString() {
        return "NOT(" + expression + ")";
    }
}
