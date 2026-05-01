package com.nijat.designpatternstasks.creational.factoryMethod2;

import java.math.BigDecimal;

public class BankTransferPaymentProcessor implements PaymentProcessor {
    @Override
    public void processPayment(BigDecimal amount) {
        System.out.println("[BankTransferPaymentProcessor] payment process completed successfully");
    }
}