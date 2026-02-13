package com.practice.unitTestDemo;

public class BillCalculator {

    private final ProductCatalog productCatalog;

    public BillCalculator(ProductCatalog productCatalog) {
        this.productCatalog = productCatalog;
    }

    public double calculateTaxPercent(String productName) {
        validateProductName(productName);
        Product product = productCatalog.findByName(productName);
        return product.getCategory().getTaxPercent();
    }

    public double calculateTaxAmount(String productName, int quantity) {
        validateProductName(productName);
        validateQuantity(quantity);

        Product product = productCatalog.findByName(productName);
        double totalPrice = product.getPrice() * quantity;
        return (totalPrice * product.getCategory().getTaxPercent()) / 100;
    }

    public double calculateTotalAmount(String productName, int quantity) {
        validateProductName(productName);
        validateQuantity(quantity);

        Product product = productCatalog.findByName(productName);
        double totalPrice = product.getPrice() * quantity;
        double taxAmount = calculateTaxAmount(productName, quantity);
        return totalPrice + taxAmount;
    }

    private void validateProductName(String productName) {
        if (productName == null || productName.isBlank()) {
            throw new IllegalArgumentException("Product name cannot be null or blank");
        }
    }

    private void validateQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }
    }
}
