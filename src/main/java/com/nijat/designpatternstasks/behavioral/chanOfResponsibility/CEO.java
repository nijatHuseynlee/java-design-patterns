package com.nijat.designpatternstasks.behavioral.chanOfResponsibility;

public class CEO implements Approver {
    private Approver nextApprover;

    @Override
    public void setNext(Approver approver) {
        this.nextApprover = approver;
    }

    @Override
    public void approve(ExpenseRequest request) {
        System.out.println("[CEO] Approved $" + request.getAmount() + " for '" + request.getDescription() + "' requested by " + request.getEmployeeName());
    }
}
