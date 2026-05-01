package com.nijat.designpatternstasks.structural.adapter;

import com.nijat.designpatternstasks.structural.adapter.stripe.StripeApi;
import com.nijat.designpatternstasks.structural.adapter.stripe.StripeResponse;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class StripeAdapter implements PaymentGateway {
    private final StripeApi stripeApi;
    private final String token;
    private final String currency;
    private String chargeId;

    public StripeAdapter(StripeApi stripeApi, String token, String currency) {
        this.stripeApi = stripeApi;
        this.token = token;
        this.currency = currency;
    }

    @Override
    public boolean processPayment(String customerId, BigDecimal amount) {
        BigDecimal scaled = amount.setScale(2, RoundingMode.HALF_UP);
        int cents = scaled.movePointRight(2).intValueExact();

        StripeResponse stripeResponse = stripeApi.charge(token, cents, currency);

        chargeId = stripeApi.getChargeId();

        return stripeResponse.status();
    }

    @Override
    public String getTransactionId() {
        return chargeId;
    }
}
