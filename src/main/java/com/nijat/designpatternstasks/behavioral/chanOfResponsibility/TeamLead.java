package com.nijat.designpatternstasks.behavioral.chanOfResponsibility;

import java.math.BigDecimal;

public class TeamLead implements Approver {
    private Approver nextApprover;

    @Override
    public void setNext(Approver approver) {
        this.nextApprover = approver;
    }

    @Override
    public void approve(ExpenseRequest request) {
        if (request.getAmount().compareTo(new BigDecimal("100")) <= 0) {
            System.out.println("[TeamLead] Approved $" + request.getAmount() + " for '" + request.getDescription() + "' requested by " + request.getEmployeeName());
        } else if(nextApprover != null) {
            nextApprover.approve(request);
        } else {
            System.out.println("No approver available for this request");
        }
    }
}
