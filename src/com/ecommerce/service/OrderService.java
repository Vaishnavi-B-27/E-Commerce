package com.ecommerce.service;

import com.ecommerce.exception.InsufficientCreditException;
import com.ecommerce.exception.OrderAlreadyCancelledException;
import com.ecommerce.exception.OrderException;
import com.ecommerce.exception.OrderNotEligibleException;
import com.ecommerce.exception.OrderNotFoundException;
import com.ecommerce.exception.OutOfStockException;
import com.ecommerce.exception.PaymentDeclinedException;
import com.ecommerce.exception.PaymentException;
import com.ecommerce.exception.PaymentGatewayException;
import com.ecommerce.exception.PriceChangedException;
import com.ecommerce.exception.ProductException;
import com.ecommerce.exception.ProductNotFoundException;
import com.ecommerce.model.Order;
import com.ecommerce.model.OrderStatus;
import com.ecommerce.model.Product;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class OrderService {
    private final Map<String, Product> products = new HashMap<>();
    private final Map<String, Order> orders = new HashMap<>();
    private BigDecimal customerCredit = new BigDecimal("500.00");

    public OrderService() {
        products.put("P-100", new Product("P-100", "Keyboard", new BigDecimal("89.99"), 5));
        products.put("P-200", new Product("P-200", "Monitor", new BigDecimal("299.99"), 1));

        orders.put("O-100", new Order("O-100", new BigDecimal("89.99"), LocalDate.now().minusDays(5), OrderStatus.PLACED));
        orders.put("O-200", new Order("O-200", new BigDecimal("299.99"), LocalDate.now().minusDays(2), OrderStatus.CANCELLED));
        orders.put("O-300", new Order("O-300", new BigDecimal("129.99"), LocalDate.now().minusDays(45), OrderStatus.SHIPPED));
    }

    public Order placeOrder(String productId, int quantity, BigDecimal expectedPrice)
            throws ProductException, PaymentException {
        Product product = products.get(productId);
        if (product == null) {
            throw new ProductNotFoundException(productId);
        }
        if (product.getAvailableQty() < quantity) {
            throw new OutOfStockException(productId, quantity, product.getAvailableQty());
        }
        if (product.getPrice().compareTo(expectedPrice) != 0) {
            throw new PriceChangedException(expectedPrice, product.getPrice());
        }

        BigDecimal total = product.getPrice().multiply(BigDecimal.valueOf(quantity));
        processPayment(total);

        product.reduceStock(quantity);
        Order order = new Order("O-" + (orders.size() + 1), total, LocalDate.now(), OrderStatus.PLACED);
        orders.put(order.getId(), order);
        return order;
    }

    public void cancelOrder(String orderId) throws OrderException {
        Order order = findOrder(orderId);
        if (order.getStatus() == OrderStatus.CANCELLED) {
            throw new OrderAlreadyCancelledException(orderId);
        }
        if (order.getStatus() == OrderStatus.SHIPPED || order.getStatus() == OrderStatus.RETURNED) {
            throw new OrderNotEligibleException(orderId, "cancellation");
        }
        order.setStatus(OrderStatus.CANCELLED);
    }

    public void returnOrder(String orderId) throws OrderException {
        Order order = findOrder(orderId);
        boolean returnWindowExpired = order.getOrderDate().isBefore(LocalDate.now().minusDays(30));
        if (order.getStatus() == OrderStatus.CANCELLED || returnWindowExpired) {
            throw new OrderNotEligibleException(orderId, "return/refund");
        }
        order.setStatus(OrderStatus.RETURNED);
    }

    public void checkPaymentGateway() {
        try {
            throw new IllegalStateException("Gateway timeout");
        } catch (IllegalStateException ex) {
            throw new PaymentGatewayException("Payment gateway is temporarily unavailable", ex);
        }
    }

    private Order findOrder(String orderId) throws OrderNotFoundException {
        Order order = orders.get(orderId);
        if (order == null) {
            throw new OrderNotFoundException(orderId);
        }
        return order;
    }

    private void processPayment(BigDecimal total) throws PaymentException {
        if (total.compareTo(BigDecimal.ZERO) <= 0) {
            throw new PaymentDeclinedException("Amount must be greater than zero");
        }
        if (total.compareTo(customerCredit) > 0) {
            throw new InsufficientCreditException(total, customerCredit);
        }
        customerCredit = customerCredit.subtract(total);
    }
}
