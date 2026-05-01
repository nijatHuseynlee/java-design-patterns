package com.nijat.designpatternstasks.behavioral.chanOfResponsibility;

import java.math.BigDecimal;

public class MainApp {
    public static void main(String[] args) {
        Approver teamLead = new TeamLead();
        Approver manager = new Manager();
        Approver director = new Director();
        Approver vp = new VP();
        Approver ceo = new CEO();

        // Build the chain
        teamLead.setNext(manager);
        manager.setNext(director);
        director.setNext(vp);
        vp.setNext(ceo);

        ExpenseRequest lunch = new ExpenseRequest("John", new BigDecimal(50), "Team lunch");
        teamLead.approve(lunch);

        ExpenseRequest test = new ExpenseRequest("John", new BigDecimal(500), "Test");
        teamLead.approve(test);

        ExpenseRequest software = new ExpenseRequest("Alice", new BigDecimal(5000), "Software license");
        teamLead.approve(software);

        ExpenseRequest server = new ExpenseRequest("Bob", new BigDecimal(75000), "New server infrastructure");
        teamLead.approve(server);

        // Dynamic chain - skip some levels for urgent requests
        Approver urgentChain = new Director();
        urgentChain.setNext(ceo);

        ExpenseRequest urgent = new ExpenseRequest("Eve", new BigDecimal(8000), "Emergency repair");
        urgentChain.approve(urgent);
    }
}
