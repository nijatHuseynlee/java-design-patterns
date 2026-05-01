package com.nijat.designpatternstasks.behavioral.observer;

import java.math.BigDecimal;

public interface Investor {
    public void notifyInvestor(String companyName, BigDecimal oldPrice, BigDecimal newPrice);
}
