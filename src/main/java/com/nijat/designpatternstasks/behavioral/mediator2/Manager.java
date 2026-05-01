package com.nijat.designpatternstasks.behavioral.mediator2;

public class Manager extends Employee {
    public Manager(ChatMediator mediator, String name) {
        super(mediator, name, "MANAGER");
    }

    @Override
    public void receive(String message, String senderName) {
        System.out.println("[Manager] " + name + " received from " + senderName + ": " + "\"" + message + "\"");
    }
}
