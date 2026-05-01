package com.nijat.designpatternstasks.behavioral.mediator2;

import java.util.ArrayList;
import java.util.List;

public class TeamChatRoom implements ChatMediator{
    private final List<Employee> colleagues = new ArrayList<>();
    private int messageCount = 0;

    @Override
    public void sendMessage(String message, Employee sender, Employee recipient) {
        messageCount++;
        System.out.println("[MSG #" + messageCount + "] " + sender.getName() + " → " + recipient.getName() + " : " + message);
        recipient.receive(message, sender.getName());
    }

    @Override
    public void broadcastMessage(String message, Employee sender) {
        messageCount++;
        System.out.println("[MSG #" + messageCount + "] " + sender.getName() + " → All : " + message);

        for (Employee employee : colleagues) {
            if(employee != sender) {
                employee.receive(message, sender.getName());
            }
        }
    }

    @Override
    public void broadcastToRole(String message, Employee sender, String role) {
        messageCount++;
        System.out.println("[MSG #" + messageCount + "] " + sender.getName() + " → " + role + " : " + message);

        for (Employee employee : colleagues) {
            if(employee != sender && employee.getRole().equals(role)) {
                employee.receive(message, sender.getName());
            }
        }
    }

    @Override
    public void addEmployee(Employee employee) {
        if(!colleagues.contains(employee)){
            colleagues.add(employee);
            System.out.println("[ROOM] " + employee.getName() + " (" + employee.getRole() + ") joined the chat");
        }
    }

    @Override
    public void removeEmployee(Employee employee) {
        colleagues.remove(employee);
        System.out.println("[ROOM] " + employee.getName() + " (" + employee.getRole() + ") left the chat");
    }
}
