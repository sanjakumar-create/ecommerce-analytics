package com.ecommerce.model;

import java.time.LocalDateTime;

public class Purchase {
    private String productId;
    private int quantity;
    private LocalDateTime timestamp;

    public Purchase(String productId, int quantity, LocalDateTime timestamp) {
        this.productId = productId;
        this.quantity = quantity;
        this.timestamp = timestamp;
    }

    public String getProductId() { return productId; }
    public int getQuantity() { return quantity; }
    public LocalDateTime getTimestamp() { return timestamp; }
}