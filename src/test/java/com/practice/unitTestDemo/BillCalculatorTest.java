package com.practice.unitTestDemo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BillCalculatorTest {

    private final ProductCatalog productCatalog = new ProductCatalog();
    private final BillCalculator calculator = new BillCalculator(productCatalog);

    // calculateTaxPercent test cases
    @Test
    void shouldReturnTaxPercent_ForProduct() {
        double taxPercent = calculator.calculateTaxPercent("Wheat Flour");
        assertEquals(5.0, taxPercent);
    }

    @Test
    void shouldThrowException_WhenProductNameInCalculatingTaxPercent_IsNull() {
        assertThrows(IllegalArgumentException.class, () ->
                calculator.calculateTaxPercent(null));
    }

    // calculateTaxAmount test cases
    @Test
    void shouldReturnTaxAmount_ForProduct() {
        double taxAmount = calculator.calculateTaxAmount("Wheat Flour", 1);
        assertEquals(5.0, taxAmount);
    }

    // calculateTotalAmount test cases
    @Test
    void shouldReturnTotalAmount_ForProduct() {
        double totalAmount = calculator.calculateTotalAmount("Wheat Flour", 1);
        assertEquals(105.0, totalAmount);
    }

    @Test
    void shouldCalculateTotal_ForMultipleQuantity() {
        double totalAmount = calculator.calculateTotalAmount("Wheat Flour", 2);
        assertEquals(210.0, totalAmount);
    }

    @Test
    void shouldThrowException_WhenProductNotFound() {
        assertThrows(IllegalArgumentException.class, () ->
                calculator.calculateTotalAmount("Test", 1));
    }

    @Test
    void shouldThrowException_WhenProductNameIsNull() {
        assertThrows(IllegalArgumentException.class, () ->
                calculator.calculateTotalAmount(null, 1));
    }

    @Test
    void shouldThrowException_WhenProductNameIsBlank() {
        assertThrows(IllegalArgumentException.class, () ->
                calculator.calculateTotalAmount("   ", 1));
    }

    @Test
    void shouldThrowException_WhenQuantityIsZero() {
        assertThrows(IllegalArgumentException.class, () ->
                calculator.calculateTotalAmount("Wheat Flour", 0));
    }

    @Test
    void shouldThrowException_WhenQuantityIsNegative() {
        assertThrows(IllegalArgumentException.class, () ->
                calculator.calculateTotalAmount("Wheat Flour", -1));
    }
}
