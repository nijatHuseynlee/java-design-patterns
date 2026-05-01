package com.nijat.designpatternstasks.behavioral.command2;

import java.util.ArrayList;
import java.util.List;

public class Waiter {
    private final List<Command> queue = new ArrayList<>();
    private final String table;

    public Waiter(String table) {
        this.table = table;
        System.out.println("[" + table + "] Waiter taking orders...");
    }

    public void takeOrder(Command command) {
        queue.add(command);
        System.out.println("[QUEUE] " + command.getDescription());
    }

    public void sendOrders() {
        if (queue.isEmpty()) {
            System.out.println("No order yet");
            return;
        }
        System.out.println("[SEND] Sending " + queue.size() + " orders to kitchen/bar...");

        for (Command command : queue) {
            command.execute();
        }

        System.out.println("[SEND] All orders sent.");

        OrderHistory history = new OrderHistory(table, new ArrayList<>(queue));
        HistoryRegistry.register(history);

        queue.clear();
    }

    public void cancelLastOrder() {
        if (queue.isEmpty()) {
            System.out.println("No order yet");
            return;
        }
        Command lastCommand = queue.removeLast();

        System.out.println("[CANCEL] Removed last order: " + lastCommand.getDescription());
    }

    public void printOrderSlip() {
        System.out.println("=== Order Slip (" + table + ") ===");
        for(int i = 0; i < queue.size(); i++) {
            System.out.println((i + 1) + ". " + queue.get(i).getDescription());
        }
    }
}
