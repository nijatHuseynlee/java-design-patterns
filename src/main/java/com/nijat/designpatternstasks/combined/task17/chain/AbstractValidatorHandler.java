package com.nijat.designpatternstasks.combined.task17.chain;

import com.nijat.designpatternstasks.combined.task17.decorator.OrderComponent;

public abstract class AbstractValidatorHandler implements OrderValidator {
    protected OrderValidator next;

    @Override
    public void setNext(OrderValidator next) {
        this.next = next;
    }

    public abstract ValidationResult validate(OrderComponent orderComponent);
}
