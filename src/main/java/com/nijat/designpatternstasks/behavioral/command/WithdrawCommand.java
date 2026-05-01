package com.nijat.designpatternstasks.behavioral.command;

public class WithdrawCommand implements Command {
    private final BankAccount account;
    private final double amount;

    public WithdrawCommand(BankAccount account, double amount) {
        this.account = account;
        this.amount = amount;
    }

    @Override
    public void execute() {
        account.withdraw(amount);
    }

    @Override
    public void undo() {
        account.deposit(amount);
    }

    @Override
    public String getDescription() {
        return String.format("WithdrawCommand    → %-5s -%.2f", account.getOwner(), amount);
    }
}
