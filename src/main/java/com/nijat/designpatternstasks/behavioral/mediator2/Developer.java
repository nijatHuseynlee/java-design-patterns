package com.nijat.designpatternstasks.behavioral.mediator2;

public class Developer extends Employee {
    public Developer(ChatMediator mediator, String name) {
        super(mediator, name, "DEVELOPER");
    }

    @Override
    public void receive(String message, String senderName) {
        System.out.println("[Dev] " + name + " received from " + senderName + ": " + "\"" + message + "\"");
    }
}
