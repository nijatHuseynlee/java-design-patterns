package com.nijat.designpatternstasks.behavioral.mediator2;

public abstract class Employee {
    protected ChatMediator mediator;
    protected String name;
    protected String role;    // "MANAGER", "DEVELOPER", "DESIGNER"

    public Employee(ChatMediator mediator, String name, String role) {
        this.mediator = mediator;
        this.name = name;
        this.role = role;
    }

    public abstract void receive(String message, String senderName);

    public void sendTo(Employee recipient, String message)  {
        mediator.sendMessage(message, this, recipient);
    }

    public void broadcast(String message) {
        mediator.broadcastMessage(message, this);
    }

    public void broadcastToRole(String message, String role) {
        mediator.broadcastToRole(message, this, role);
    }

    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }
}
