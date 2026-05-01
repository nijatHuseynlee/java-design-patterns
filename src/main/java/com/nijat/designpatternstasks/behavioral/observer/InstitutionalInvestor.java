package com.nijat.designpatternstasks.behavioral.observer;

import java.math.BigDecimal;

public class InstitutionalInvestor implements Investor {
    private final String name;

    public InstitutionalInvestor(String name) {
        this.name = name;
    }

    @Override
    public void notifyInvestor(String companyName, BigDecimal oldPrice, BigDecimal newPrice) {
        System.out.println("[" + name + "] " +  companyName + " price updated: " + "$" + oldPrice + " -> $" + newPrice + " | Volume impact: HIGH");
    }
}
