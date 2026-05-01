package com.nijat.designpatternstasks.creational.factoryMethod2;

import java.math.BigDecimal;

public class PayPalPaymentProcessor implements PaymentProcessor {
    @Override
    public void processPayment(BigDecimal amount) {
        System.out.println("[PayPalPaymentProcessor] payment process completed successfully");
    }
}
