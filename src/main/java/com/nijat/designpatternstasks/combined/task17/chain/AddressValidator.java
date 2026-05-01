package com.nijat.designpatternstasks.combined.task17.chain;

import com.nijat.designpatternstasks.combined.task17.decorator.OrderComponent;

public class AddressValidator extends AbstractValidatorHandler {
    @Override
    public ValidationResult validate(OrderComponent orderComponent) {
        if(orderComponent.getOrder().getShippingAdress().contains("Baku")) {
            return new ValidationResult(false, "No shipping for Baku");
        }

        if(next != null) {
            return next.validate(orderComponent);
        }

        return new ValidationResult(true, "");
    }
}
