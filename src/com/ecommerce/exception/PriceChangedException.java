package com.ecommerce.exception;

import java.math.BigDecimal;

public class PriceChangedException extends ProductException {
    public static final String ERROR_CODE = "PROD-003";

    private final BigDecimal oldPrice;
    private final BigDecimal newPrice;

    public PriceChangedException(BigDecimal oldPrice, BigDecimal newPrice) {
        super(ERROR_CODE, "Product price changed from " + oldPrice + " to " + newPrice);
        this.oldPrice = oldPrice;
        this.newPrice = newPrice;
    }

    public BigDecimal getOldPrice() {
        return oldPrice;
    }

    public BigDecimal getNewPrice() {
        return newPrice;
    }
}
