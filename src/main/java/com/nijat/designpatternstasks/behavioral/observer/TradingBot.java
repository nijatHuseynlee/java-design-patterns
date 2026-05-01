package com.nijat.designpatternstasks.behavioral.observer;

import java.math.BigDecimal;

public class TradingBot implements Investor {
    private final String name;
    private final BigDecimal threshold;

    public TradingBot(String name, BigDecimal threshold) {
        this.name = name;
        this.threshold = threshold;
    }

    @Override
    public void notifyInvestor(String companyName, BigDecimal oldPrice, BigDecimal newPrice) {
        System.out.println("[" + name + "] " + companyName + " at " + "$" + newPrice + " - SELL SIGNAL (above threshold $" + threshold + ")");
    }
}
