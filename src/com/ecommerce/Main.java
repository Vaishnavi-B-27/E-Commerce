package com.ecommerce;

import com.ecommerce.exception.EcommerceException;
import com.ecommerce.exception.InsufficientCreditException;
import com.ecommerce.exception.OrderAlreadyCancelledException;
import com.ecommerce.exception.OrderNotEligibleException;
import com.ecommerce.exception.OutOfStockException;
import com.ecommerce.exception.PaymentGatewayException;
import com.ecommerce.exception.PriceChangedException;
import com.ecommerce.model.Order;
import com.ecommerce.service.OrderService;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        OrderService orderService = new OrderService();

        placeOrder(orderService, "P-100", 2, new BigDecimal("89.99"));
        placeOrder(orderService, "P-200", 5, new BigDecimal("299.99"));
        placeOrder(orderService, "P-100", 1, new BigDecimal("79.99"));
        placeOrder(orderService, "P-200", 2, new BigDecimal("299.99"));

        cancelOrder(orderService, "O-200");
        returnOrder(orderService, "O-300");

        try {
            orderService.checkPaymentGateway();
        } catch (PaymentGatewayException ex) {
            System.out.println("Unchecked system error: " + ex.getMessage());
            System.out.println("Wrapped cause: " + ex.getCause().getMessage());
        }
    }

    private static void placeOrder(OrderService orderService, String productId, int quantity, BigDecimal expectedPrice) {
        try {
            Order order = orderService.placeOrder(productId, quantity, expectedPrice);
            System.out.println("Order placed successfully: " + order.getId());
        } catch (OutOfStockException ex) {
            System.out.println(ex.getErrorCode() + " Out of stock for " + ex.getProductId()
                    + ". Requested: " + ex.getRequestedQty() + ", available: " + ex.getAvailableQty());
        } catch (PriceChangedException ex) {
            System.out.println(ex.getErrorCode() + " Price changed from " + ex.getOldPrice()
                    + " to " + ex.getNewPrice());
        } catch (InsufficientCreditException ex) {
            System.out.println(ex.getErrorCode() + " Required: " + ex.getRequired()
                    + ", available: " + ex.getAvailable());
        } catch (EcommerceException ex) {
            System.out.println(ex.getErrorCode() + " " + ex.getMessage());
        }
    }

    private static void cancelOrder(OrderService orderService, String orderId) {
        try {
            orderService.cancelOrder(orderId);
            System.out.println("Order cancelled successfully: " + orderId);
        } catch (OrderAlreadyCancelledException ex) {
            System.out.println(ex.getErrorCode() + " " + ex.getMessage());
        } catch (OrderNotEligibleException ex) {
            System.out.println(ex.getErrorCode() + " " + ex.getMessage());
        } catch (EcommerceException ex) {
            System.out.println(ex.getErrorCode() + " " + ex.getMessage());
        }
    }

    private static void returnOrder(OrderService orderService, String orderId) {
        try {
            orderService.returnOrder(orderId);
            System.out.println("Order returned successfully: " + orderId);
        } catch (OrderNotEligibleException ex) {
            System.out.println(ex.getErrorCode() + " " + ex.getMessage());
        } catch (EcommerceException ex) {
            System.out.println(ex.getErrorCode() + " " + ex.getMessage());
        }
    }
}
