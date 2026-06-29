package com.ecommerce.exception;

public class ProductException extends EcommerceException {
    public ProductException(String errorCode, String message) {
        super(errorCode, message);
    }

    public ProductException(String errorCode, String message, Throwable cause) {
        super(errorCode, message, cause);
    }
}
