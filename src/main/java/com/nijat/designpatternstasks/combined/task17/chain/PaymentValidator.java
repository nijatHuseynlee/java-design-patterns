package com.nijat.designpatternstasks.combined.task17.chain;

import com.nijat.designpatternstasks.combined.task17.decorator.OrderComponent;

import java.math.BigDecimal;

public class PaymentValidator extends AbstractValidatorHandler {
    @Override
    public ValidationResult validate(OrderComponent orderComponent) {
        if(orderComponent.calculateTotal().compareTo(new BigDecimal("1000")) > 0 && !orderComponent.getOrder().getPaymentMethod().equals("apple_pay")) {
            return new ValidationResult(false, "Orders over $1000 only can pay by Apple pay");
        }

        if(next != null) {
            return next.validate(orderComponent);
        }

        return new ValidationResult(true, "");
    }
}
