package com.nijat.designpatternstasks.behavioral.chanOfResponsibility;

public interface Approver {
    public void setNext(Approver approver);

    public void approve(ExpenseRequest request);
}
