package com.nijat.designpatternstasks.structural.adapter;

import java.math.BigDecimal;

public interface PaymentGateway {
    public boolean processPayment(String customerId, BigDecimal amount);

    public String getTransactionId();
}
