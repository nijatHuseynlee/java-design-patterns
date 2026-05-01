package com.nijat.designpatternstasks.structural.adapter.paypal;

import java.math.BigDecimal;
import java.util.UUID;

public class PayPalService {
    private String referenceNumber;

    public PayPalResult executePayment(String email, BigDecimal amount) {
        referenceNumber = UUID.randomUUID().toString();

        System.out.println("[PayPalService] successfull payment. Email: " + email + ", amount: " + amount);

        return new PayPalResult(
            referenceNumber,
            true, //status
            email,
            amount
        );
    }

    public String getReferenceNumber() {
        return this.referenceNumber;
    }
}
