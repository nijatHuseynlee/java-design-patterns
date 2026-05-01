package com.nijat.designpatternstasks.behavioral.mediator2;

public interface ChatMediator {
    void sendMessage(String message, Employee sender, Employee recipient);
    void broadcastMessage(String message, Employee sender);
    void broadcastToRole(String message, Employee sender, String role);
    void addEmployee(Employee employee);
    void removeEmployee(Employee employee);
}
