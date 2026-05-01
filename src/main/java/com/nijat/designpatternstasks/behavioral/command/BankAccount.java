package com.nijat.designpatternstasks.behavioral.command;

public class BankAccount {
    private final String owner;
    private double balance;

    public BankAccount(String owner, double initialBalance) {
        this.owner = owner;
        this.balance = initialBalance;
        System.out.printf("[ACCOUNT] %-5s created | balance: %.2f%n", owner, balance);
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.printf("[EXECUTE] %-5s deposited %7.2f | balance: %.2f%n", owner, amount, balance);
    }

    public void withdraw(double amount) {
        if (amount > balance) {
            throw new InsufficientFundsException(owner, balance, amount);
        }
        balance -= amount;
        System.out.printf("[EXECUTE] %-5s withdrew  %7.2f | balance: %.2f%n", owner, amount, balance);
    }

    public double getBalance() { return balance; }
    public String getOwner()   { return owner; }
}
