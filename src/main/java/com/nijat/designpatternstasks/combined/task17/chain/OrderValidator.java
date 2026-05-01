package com.nijat.designpatternstasks.combined.task17.chain;

import com.nijat.designpatternstasks.combined.task17.decorator.OrderComponent;

public interface OrderValidator {
    public void setNext(OrderValidator validator);

    public ValidationResult validate(OrderComponent orderComponent);
}
