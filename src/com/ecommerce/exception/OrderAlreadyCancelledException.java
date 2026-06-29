package com.ecommerce.exception;

public class OrderAlreadyCancelledException extends OrderException {
    public static final String ERROR_CODE = "ORD-002";

    public OrderAlreadyCancelledException(String orderId) {
        super(ERROR_CODE, "Order is already cancelled: " + orderId);
    }
}
