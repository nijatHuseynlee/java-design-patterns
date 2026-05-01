package com.nijat.designpatternstasks.creational.factoryMethod2;

import java.math.BigDecimal;

public class CryptocurrencyPaymentProcessor  implements PaymentProcessor {
    @Override
    public void processPayment(BigDecimal amount) {
        System.out.println("[CryptocurrencyPaymentProcessor] payment process completed successfully");
    }
}