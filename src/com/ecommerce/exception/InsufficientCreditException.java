package com.ecommerce.exception;

import java.math.BigDecimal;

public class InsufficientCreditException extends PaymentException {
    public static final String ERROR_CODE = "PAY-002";

    private final BigDecimal required;
    private final BigDecimal available;

    public InsufficientCreditException(BigDecimal required, BigDecimal available) {
        super(ERROR_CODE, "Insufficient credit. Required: " + required + ", available: " + available);
        this.required = required;
        this.available = available;
    }

    public BigDecimal getRequired() {
        return required;
    }

    public BigDecimal getAvailable() {
        return available;
    }
}
