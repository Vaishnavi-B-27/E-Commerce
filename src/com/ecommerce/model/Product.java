package com.ecommerce.model;

import java.math.BigDecimal;

public class Product {
    private final String id;
    private final String name;
    private final BigDecimal price;
    private int availableQty;

    public Product(String id, String name, BigDecimal price, int availableQty) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.availableQty = availableQty;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public int getAvailableQty() {
        return availableQty;
    }

    public void reduceStock(int quantity) {
        availableQty -= quantity;
    }
}
