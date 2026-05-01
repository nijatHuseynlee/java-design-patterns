package com.nijat.designpatternstasks.behavioral.mediator2;

public class MainApp {
    public static void main(String[] args) {
        System.out.println("=== Team Chat Room ===");
        System.out.println();

        TeamChatRoom teamChatRoom = new TeamChatRoom();
        Manager alice = new Manager(teamChatRoom, "Alice");
        Developer bob = new Developer(teamChatRoom, "Bob");
        Developer carol = new Developer(teamChatRoom, "Carol");
        Designer dave = new  Designer(teamChatRoom, "Dave");

        teamChatRoom.addEmployee(alice);
        teamChatRoom.addEmployee(bob);
        teamChatRoom.addEmployee(carol);
        teamChatRoom.addEmployee(dave);

        System.out.println();
        System.out.println("--- Direct Messages ---");
        alice.sendTo(bob, "Can you review the PR?");
        bob.sendTo(alice, "Sure, will do!");

        System.out.println();
        System.out.println("--- Broadcast ---");
        alice.broadcast("Team standup in 5 minutes!");

        System.out.println();
        System.out.println("--- Role Broadcast ---");
        alice.broadcastToRole("Please push your changes before EOD.", "DEVELOPER");

        System.out.println();
        System.out.println("--- Leave and Rejoin ---");
        teamChatRoom.removeEmployee(bob);
        alice.broadcast("Updated the roadmap doc.");
        System.out.println();
        teamChatRoom.addEmployee(bob);
        bob.broadcast("Back online!");
    }
}
