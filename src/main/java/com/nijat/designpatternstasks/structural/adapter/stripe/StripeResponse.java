package com.nijat.designpatternstasks.structural.adapter.stripe;

public record StripeResponse(
        boolean status,
        String chargeId,
        String token,
        int amountInCents,
        String currency
) {
}
