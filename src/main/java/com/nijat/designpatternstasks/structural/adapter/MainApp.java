package com.nijat.designpatternstasks.structural.adapter;

import com.nijat.designpatternstasks.structural.adapter.paypal.PayPalService;
import com.nijat.designpatternstasks.structural.adapter.square.SquareClient;
import com.nijat.designpatternstasks.structural.adapter.stripe.StripeApi;

import java.math.BigDecimal;

public class MainApp {
    public static void main(String[] args) {
        PaymentGateway paypalGateway = new PayPalAdapter(new PayPalService(), "test@gmai.com");
        CheckoutService checkout1 = new CheckoutService(paypalGateway);
        checkout1.checkout("cust001", new BigDecimal("100.00"));

        System.out.println();

        PaymentGateway squareGateway = new SquareAdapter(new SquareClient(), "account001");
        CheckoutService checkout2 = new CheckoutService(squareGateway);
        checkout2.checkout("cust002", new BigDecimal("120.00"));

        System.out.println();

        PaymentGateway stripeGateway = new StripeAdapter(new StripeApi(), "customer-token", "USD");
        CheckoutService checkout3 = new CheckoutService(stripeGateway);
        checkout3.checkout("cust003", new BigDecimal("899.99"));
    }
}
