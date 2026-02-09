package com.ecommerce;

import com.ecommerce.model.Product;
import com.ecommerce.model.Purchase;
import com.ecommerce.repository.ProductRepository;
import com.ecommerce.repository.PurchaseRepository;
import com.ecommerce.service.AnalyticsService;

import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        System.out.println("E-commerce Analytics App Started");

        // 1. Initialize Repositories (Data Layer)
        ProductRepository productRepo = new ProductRepository();
        PurchaseRepository purchaseRepo = new PurchaseRepository();

        // 2. Initialize Service and "Inject" the repository (Service Layer)
        AnalyticsService analyticsService = new AnalyticsService(purchaseRepo);

        // 3. Seed Data (Pretend we are adding products to our database)
        Product laptop = new Product("p1", "MacBook Pro", "Electronics", 1999.99);
        Product phone = new Product("p2", "iPhone 15", "Electronics", 999.99);
        //Product mouce=new Product("p3", "Wireless Mouse", "Accessories", 25.00);
       // Product keyboard= new Product("p4", "Mechanical Keyboard", "Accessories", 120.00);
        //Product monitor =new Product("p5", "Monitor 27 inch", "Electronics", 350.00);
        // Adding more variety to the catalog
        productRepo.save(new Product("p3", "Wireless Mouse", "Accessories", 25.00));
        productRepo.save(new Product("p4", "Mechanical Keyboard", "Accessories", 120.00));
        productRepo.save(new Product("p5", "Monitor 27 inch", "Electronics", 350.00));

        productRepo.save(laptop);
        productRepo.save(phone);


        // 4. Seed Purchases (Pretend customers bought things)
        // Bought 2 laptops 2 days ago (Within the 7-day window)
        purchaseRepo.save(new Purchase("p1", 2, LocalDateTime.now().minusDays(2)));

        // Bought 10 phones 15 days ago (Outside 7-day, but within 30-day window)
        purchaseRepo.save(new Purchase("p2", 10, LocalDateTime.now().minusDays(15)));

        // A big sale of mice that happened yesterday (Will show up in 7-day and 30-day)
        purchaseRepo.save(new Purchase("p3", 5, LocalDateTime.now().minusDays(1)));

// A keyboard sale that happened 10 days ago (Will ONLY show up in 30-day)
        purchaseRepo.save(new Purchase("p4", 7, LocalDateTime.now().minusDays(10)));

// An old monitor sale from 45 days ago (Will NOT show up in either report)
        purchaseRepo.save(new Purchase("p5", 1, LocalDateTime.now().minusDays(45)));


        // 5. Run Analytics
        System.out.println("--- Analytics Report ---");

        String top7Days = analyticsService.getMostBoughtProduct(7);
        System.out.println("Most bought product (Last 7 days): " + top7Days);

        String top30Days = analyticsService.getMostBoughtProduct(30);
        System.out.println("Most bought product (Last 30 days): " + top30Days);
        String top2Days= analyticsService.getMostBoughtProduct(2);
        System.out.println("MOSt Bought products (Last 2 days): " +top2Days);
        String top45Days= analyticsService.getMostBoughtProduct(45);
        System.out.println("MOSt Bought products (Last 45 days): " +top45Days);
    }
}