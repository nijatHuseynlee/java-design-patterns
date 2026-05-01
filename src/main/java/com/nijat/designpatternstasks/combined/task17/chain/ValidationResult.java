package com.nijat.designpatternstasks.combined.task17.chain;

public class ValidationResult {
    private final boolean isValid;
    private final String reason;

    public boolean isValid() {
        return isValid;
    }

    public String getReason() {
        return reason;
    }

    public ValidationResult(boolean isValid, String reason) {
        this.isValid = isValid;
        this.reason = reason;
    }
}
