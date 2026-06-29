package com.ecommerce.exception;

public class PaymentException extends EcommerceException {
    public PaymentException(String errorCode, String message) {
        super(errorCode, message);
    }

    public PaymentException(String errorCode, String message, Throwable cause) {
        super(errorCode, message, cause);
    }
}
