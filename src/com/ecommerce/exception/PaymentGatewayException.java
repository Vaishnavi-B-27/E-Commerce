package com.ecommerce.exception;

public class PaymentGatewayException extends SystemException {
    public PaymentGatewayException(String message, Throwable cause) {
        super(message, cause);
    }
}
