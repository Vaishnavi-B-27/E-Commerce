package com.ecommerce.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Order {
    private final String id;
    private final BigDecimal total;
    private final LocalDate orderDate;
    private OrderStatus status;

    public Order(String id, BigDecimal total, LocalDate orderDate, OrderStatus status) {
        this.id = id;
        this.total = total;
        this.orderDate = orderDate;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }
}
