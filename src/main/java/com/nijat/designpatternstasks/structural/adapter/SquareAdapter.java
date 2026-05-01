package com.nijat.designpatternstasks.structural.adapter;

import com.nijat.designpatternstasks.structural.adapter.square.SquareClient;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class SquareAdapter implements PaymentGateway {
    private final SquareClient squareClient;
    private final String accountId;
    private Long receiptId;

    public SquareAdapter(SquareClient squareClient, String accountId) {
        this.squareClient = squareClient;
        this.accountId = accountId;
    }

    @Override
    public boolean processPayment(String customerId, BigDecimal amount) {
        BigDecimal scaled = amount.setScale(2, RoundingMode.HALF_UP);
        int cents = scaled.movePointRight(2).intValueExact();
        boolean paymentResult = squareClient.pay(cents, accountId);

        receiptId = squareClient.getReceiptId();

        return paymentResult;
    }

    @Override
    public String getTransactionId() {
        return receiptId.toString();
    }
}
