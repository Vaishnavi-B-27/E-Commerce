package com.ecommerce.exception;

public class OrderNotEligibleException extends OrderException {
    public static final String ERROR_CODE = "ORD-003";

    public OrderNotEligibleException(String orderId, String action) {
        super(ERROR_CODE, "Order " + orderId + " is not eligible for " + action);
    }
}
