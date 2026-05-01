package com.nijat.designpatternstasks.creational.factoryMethod2;

public class PaymentProcessorFactory {
    public static PaymentProcessor makePaymentProcessor(String type) {
        if(type == null || type.isEmpty()) {
            return null;
        }

        return switch (type.toUpperCase()) {
            case "APPLE_PAY" -> new ApplePayPaymentProcessor();
            case "BANK_TRANSFER" -> new BankTransferPaymentProcessor();
            case "CREDIT_CARD" -> new CreditCardPaymentProcessor();
            case "CRYPTOCURRENCY" -> new CryptocurrencyPaymentProcessor();
            case "PAYPAL" -> new PayPalPaymentProcessor();
            default -> throw new IllegalArgumentException("Unknown payment type: " + type);
        };
    }
}
