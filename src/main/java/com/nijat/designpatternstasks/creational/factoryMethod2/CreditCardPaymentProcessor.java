package com.nijat.designpatternstasks.creational.factoryMethod2;

import java.math.BigDecimal;

public class CreditCardPaymentProcessor implements PaymentProcessor {
    @Override
    public void processPayment(BigDecimal amount) {
        System.out.println("[CreditCardPaymentProcessor] payment process completed successfully");
    }
}