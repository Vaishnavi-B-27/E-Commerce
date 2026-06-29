package com.ecommerce.exception;

public class OutOfStockException extends ProductException {
    public static final String ERROR_CODE = "PROD-002";

    private final String productId;
    private final int requestedQty;
    private final int availableQty;

    public OutOfStockException(String productId, int requestedQty, int availableQty) {
        super(ERROR_CODE, "Product " + productId + " has only " + availableQty
                + " units available, but " + requestedQty + " were requested");
        this.productId = productId;
        this.requestedQty = requestedQty;
        this.availableQty = availableQty;
    }

    public String getProductId() {
        return productId;
    }

    public int getRequestedQty() {
        return requestedQty;
    }

    public int getAvailableQty() {
        return availableQty;
    }
}
