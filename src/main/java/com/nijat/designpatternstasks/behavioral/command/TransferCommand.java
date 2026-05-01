package com.nijat.designpatternstasks.behavioral.command;

public class TransferCommand implements Command {
    private final BankAccount source;
    private final BankAccount target;
    private final double amount;

    public TransferCommand(BankAccount source, BankAccount target, double amount) {
        this.source = source;
        this.target = target;
        this.amount = amount;
    }

    @Override
    public void execute() {
        source.withdraw(amount);
        target.deposit(amount);
    }

    @Override
    public void undo() {
        target.withdraw(amount);
        source.deposit(amount);
    }

    @Override
    public String getDescription() {
        return String.format("TransferCommand    → %-5s -%.2f → %s",
                source.getOwner(), amount, target.getOwner());
    }
}
