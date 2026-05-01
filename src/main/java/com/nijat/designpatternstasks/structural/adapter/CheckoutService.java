package com.nijat.designpatternstasks.structural.adapter;

import java.math.BigDecimal;

public class CheckoutService {
    private final PaymentGateway gateway;

    public CheckoutService(PaymentGateway gateway) {
        this.gateway = gateway;
    }

    public void checkout(String customerId, BigDecimal amount) {
        gateway.processPayment(customerId, amount);

        System.out.println("[CheckoutService] successfull checkout."
                + " | customerId = " + customerId
                + " | amount = " + amount
                + " | transactionId = " + gateway.getTransactionId()
        );
    }
}
