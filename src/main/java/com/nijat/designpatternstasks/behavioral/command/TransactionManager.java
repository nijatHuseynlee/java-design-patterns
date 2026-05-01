package com.nijat.designpatternstasks.behavioral.command;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class TransactionManager {
    private final List<Command> queue = new ArrayList<>();
    private final List<Command> auditLog = new ArrayList<>();
    private final Deque<Command> undoStack = new ArrayDeque<>();

    public void addCommand(Command command) {
        queue.add(command);
        System.out.println("[QUEUE] " + command.getDescription());
    }

    public void commit() {
        System.out.println("[COMMIT] Executing batch of " + queue.size() + " commands...");
        List<Command> executed = new ArrayList<>();

        try {
            for (Command command : queue) {
                command.execute();
                executed.add(command);
            }
            auditLog.addAll(executed);
            executed.forEach(undoStack::push);
            queue.clear();
            System.out.println("[COMMIT] Batch committed successfully.");
        } catch (Exception e) {
            System.out.println("❌ " + e.getClass().getSimpleName() + ": " + e.getMessage());
            System.out.println("[ROLLBACK] Rolling back " + executed.size() + " completed commands...");
            for (int i = executed.size() - 1; i >= 0; i--) {
                executed.get(i).undo();
            }
            queue.clear();
            System.out.println("[COMMIT] Batch failed and rolled back.");
        }
    }

    public void undo() {
        if (undoStack.isEmpty()) {
            System.out.println("[UNDO] Nothing to undo.");
            return;
        }
        Command last = undoStack.pop();
        System.out.println("[UNDO] " + last.getDescription() + " reversed");
        last.undo();
    }

    public void printHistory() {
        System.out.println("=== Transaction History ===");
        for (int i = 0; i < auditLog.size(); i++) {
            System.out.println((i + 1) + ". " + auditLog.get(i).getDescription());
        }
    }
}
