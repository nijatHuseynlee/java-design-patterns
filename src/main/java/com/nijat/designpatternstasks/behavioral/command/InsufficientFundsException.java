package com.nijat.designpatternstasks.behavioral.command;

public class InsufficientFundsException extends RuntimeException {
    public InsufficientFundsException(String owner, double balance, double requested) {
        super(owner + " has " + String.format("%.2f", balance)
                + ", requested " + String.format("%.2f", requested));
    }
}
