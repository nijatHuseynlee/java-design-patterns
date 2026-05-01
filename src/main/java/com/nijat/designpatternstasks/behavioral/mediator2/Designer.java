package com.nijat.designpatternstasks.behavioral.mediator2;

public class Designer extends Employee {
    public Designer(ChatMediator mediator, String name) {
        super(mediator, name, "DESIGNER");
    }

    @Override
    public void receive(String message, String senderName) {
        System.out.println("[Design] " + name + " received  from " + senderName + ":  + " + message + "\"");
    }
}
