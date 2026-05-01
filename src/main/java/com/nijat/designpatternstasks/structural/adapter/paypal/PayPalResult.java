package com.nijat.designpatternstasks.structural.adapter.paypal;

import java.math.BigDecimal;

public class PayPalResult {
    private final String referenceNumber;
    private final boolean status;
    private final String email;
    private final BigDecimal amount;

    public PayPalResult(String referenceNumber, boolean status, String email, BigDecimal amount) {
        this.referenceNumber = referenceNumber;
        this.status = status;
        this.email = email;
        this.amount = amount;
    }

    public String getReferenceNumber() {
        return referenceNumber;
    }

    public boolean isStatus() {
        return status;
    }

    public String getEmail() {
        return email;
    }

    public BigDecimal getAmount() {
        return amount;
    }
}
