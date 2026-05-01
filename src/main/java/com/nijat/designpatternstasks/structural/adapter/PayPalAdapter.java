package com.nijat.designpatternstasks.structural.adapter;

import com.nijat.designpatternstasks.structural.adapter.paypal.PayPalResult;
import com.nijat.designpatternstasks.structural.adapter.paypal.PayPalService;

import java.math.BigDecimal;

public class PayPalAdapter implements PaymentGateway {
    private final PayPalService payPalService;
    private final String email;
    private String transactionId;

    public PayPalAdapter(PayPalService payPalService, String email) {
        this.payPalService = payPalService;
        this.email = email;
    }

    @Override
    public boolean processPayment(String customerId, BigDecimal amount) {
        try {
            PayPalResult payPalResult = payPalService.executePayment(email, amount);

            transactionId = payPalResult.getReferenceNumber();

            return true;
        } catch (Exception e) {
            System.out.println("[PayPalAdapter] Something went wrong. Error: " + e.getMessage());

            return false;
        }
    }

    @Override
    public String getTransactionId() {
        return transactionId;
    }
}
