package com.ecommerce.exception;

public class OrderException extends EcommerceException {
    public OrderException(String errorCode, String message) {
        super(errorCode, message);
    }

    public OrderException(String errorCode, String message, Throwable cause) {
        super(errorCode, message, cause);
    }
}
