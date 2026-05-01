package com.nijat.designpatternstasks.behavioral.command;

public class DepositCommand implements Command {
    private final BankAccount account;
    private final double amount;

    public DepositCommand(BankAccount account, double amount) {
        this.account = account;
        this.amount = amount;
    }

    @Override
    public void execute() {
        account.deposit(amount);
    }

    @Override
    public void undo() {
        account.withdraw(amount);
    }

    @Override
    public String getDescription() {
        return String.format("DepositCommand     → %-5s +%.2f", account.getOwner(), amount);
    }
}
