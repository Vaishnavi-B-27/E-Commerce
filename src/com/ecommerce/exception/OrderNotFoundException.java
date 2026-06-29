package com.ecommerce.exception;

public class OrderNotFoundException extends OrderException {
    public static final String ERROR_CODE = "ORD-001";

    public OrderNotFoundException(String orderId) {
        super(ERROR_CODE, "Order not found: " + orderId);
    }
}
