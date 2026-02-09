package com.ecommerce.repository;

import com.ecommerce.model.Purchase;
import java.util.ArrayList;
import java.util.List;

public class PurchaseRepository {
    private List<Purchase> purchases = new ArrayList<>();

    public void save(Purchase purchase) {
        purchases.add(purchase);
    }

    public List<Purchase> findAll() {
        return purchases;
    }
}