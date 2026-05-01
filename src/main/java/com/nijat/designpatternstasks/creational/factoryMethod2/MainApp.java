package com.nijat.designpatternstasks.creational.factoryMethod2;

import java.math.BigDecimal;

public class MainApp {
    public static void main(String[] args) {
        PaymentProcessor applePayPaymentProcessor = PaymentProcessorFactory.makePaymentProcessor("APPLE_PAY");
        applePayPaymentProcessor.processPayment(new BigDecimal(100));
    }
}
