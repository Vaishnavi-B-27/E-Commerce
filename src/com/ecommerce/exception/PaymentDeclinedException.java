package com.ecommerce.exception;

public class PaymentDeclinedException extends PaymentException {
    public static final String ERROR_CODE = "PAY-001";

    private final String reason;

    public PaymentDeclinedException(String reason) {
        super(ERROR_CODE, "Payment declined: " + reason);
        this.reason = reason;
    }

    public String getReason() {
        return reason;
    }
}
