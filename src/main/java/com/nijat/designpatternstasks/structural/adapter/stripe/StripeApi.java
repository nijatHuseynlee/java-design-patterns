package com.nijat.designpatternstasks.structural.adapter.stripe;

import java.util.UUID;

public class StripeApi {
    private String chargeId;

    public StripeResponse charge(String token, int amountInCents, String currency) {
        System.out.println("[StripeApi] successfull payment. Token: " + token + ", amountInCents: " + amountInCents + ", currency: " + currency);

        chargeId = UUID.randomUUID().toString();

        return new StripeResponse(
                true,
                chargeId,
                token,
                amountInCents,
                currency
        );
    }

    public String getChargeId() {
        return chargeId;
    }
}
