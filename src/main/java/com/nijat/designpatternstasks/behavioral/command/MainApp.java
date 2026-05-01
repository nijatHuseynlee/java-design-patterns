package com.nijat.designpatternstasks.behavioral.command;

public class MainApp {
    public static void main(String[] args) {
        System.out.println("=== Bank Transaction Manager ===\n");

        BankAccount alice = new BankAccount("Alice", 1000.00);
        BankAccount bob   = new BankAccount("Bob",    500.00);

        TransactionManager manager = new TransactionManager();

        System.out.println("\n--- Batch 1: normal operations ---");
        manager.addCommand(new DepositCommand(alice, 200.00));
        manager.addCommand(new WithdrawCommand(bob, 100.00));
        manager.addCommand(new TransferCommand(alice, bob, 300.00));

        System.out.println();
        manager.commit();

        System.out.println("\n--- Undo last command ---");
        manager.undo();

        System.out.println("\n--- Batch 2: failed batch (rollback) ---");
        manager.addCommand(new WithdrawCommand(alice, 1500.00));
        manager.addCommand(new DepositCommand(bob, 1500.00));

        System.out.println();
        manager.commit();

        System.out.println();
        manager.printHistory();

        System.out.println("\n=== Final Balances ===");
        System.out.printf("Alice : %.2f%n", alice.getBalance());
        System.out.printf("Bob   : %.2f%n", bob.getBalance());
    }
}
