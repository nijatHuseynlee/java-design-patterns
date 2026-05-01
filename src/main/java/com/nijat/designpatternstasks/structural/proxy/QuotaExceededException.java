package com.nijat.designpatternstasks.structural.proxy;

public class QuotaExceededException extends RuntimeException {
    private final int monthlyLimit;
    private final int currentUsage;
    private final int textLength;

    public QuotaExceededException(int monthlyLimit, int currentUsage, int textLength) {
        this.monthlyLimit = monthlyLimit;
        this.currentUsage = currentUsage;
        this.textLength = textLength;
    }

    @Override
    public String getMessage() {
        return "Monthly quota of " + monthlyLimit + " chars exceeded. Used: " + currentUsage + ", Requested: " + textLength;
    }
}
