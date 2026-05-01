package com.nijat.designpatternstasks.behavioral.observer;

import java.math.BigDecimal;

public class IndividualInvestor implements Investor {
    private final String name;

    public IndividualInvestor(String name) {
        this.name = name;
    }

    @Override
    public void notifyInvestor(String companyName, BigDecimal oldPrice, BigDecimal newPrice) {
        System.out.println("[" + name + "] " + companyName + " price updated: " + "$" + oldPrice + " -> $" + newPrice);
    }
}
