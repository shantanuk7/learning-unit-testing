package com.practice.unitTestDemo;

import java.util.HashMap;
import java.util.Map;

public class ProductCatalog {

    private final Map<String, Product> products = new HashMap<>();

    public ProductCatalog() {
        products.put("Wheat Flour",
                new Product("Wheat Flour", Category.FOOD, 100.0));

        products.put("Facewash",
                new Product("Facewash", Category.COSMETICS, 200.0));

        products.put("Phone",
                new Product("Phone", Category.ELECTRONICS, 1000.0));
    }

    public Product findByName(String name) {
        if (!products.containsKey(name)) {
            throw new IllegalArgumentException("Product not found");
        }
        return products.get(name);
    }
}
