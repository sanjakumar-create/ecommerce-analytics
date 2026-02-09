package com.ecommerce.service;

import com.ecommerce.model.Purchase;
import com.ecommerce.repository.PurchaseRepository;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AnalyticsService {
    private final PurchaseRepository purchaseRepository;

    // We pass the repository into the service (Dependency Injection)
    public AnalyticsService(PurchaseRepository purchaseRepository) {
        this.purchaseRepository = purchaseRepository;
    }

    public String getMostBoughtProduct(int days) {
        List<Purchase> allPurchases = purchaseRepository.findAll();
        LocalDateTime cutoffDate = LocalDateTime.now().minusDays(days);

        // Map to store: ProductID -> Total Quantity
        Map<String, Integer> productCounts = new HashMap<>();

        for (Purchase p : allPurchases) {
            if (p.getTimestamp().isAfter(cutoffDate)) {
                productCounts.put(p.getProductId(),
                        productCounts.getOrDefault(p.getProductId(), 0) + p.getQuantity());
            }
        }

        // Find the ID with the maximum value in the map
        return productCounts.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("No purchases found in this period");
    }
}