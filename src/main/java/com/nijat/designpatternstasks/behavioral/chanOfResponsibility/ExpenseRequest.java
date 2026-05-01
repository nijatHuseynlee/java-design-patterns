package com.nijat.designpatternstasks.behavioral.chanOfResponsibility;

import java.math.BigDecimal;

public class ExpenseRequest {
    private String employeeName;
    private BigDecimal amount;
    private String description;

    public ExpenseRequest(String employeeName, BigDecimal amount, String description) {
        this.employeeName = employeeName;
        this.amount = amount;
        this.description = description;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getDescription() {
        return description;
    }
}
