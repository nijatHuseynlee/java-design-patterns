package com.nijat.designpatternstasks.creational.factoryMethod2;

import java.math.BigDecimal;

public class ApplePayPaymentProcessor implements PaymentProcessor{
    @Override
    public void processPayment(BigDecimal amount) {
        System.out.println("[ApplePayPaymentProcessor] payment process completed successfully");
    }
}
