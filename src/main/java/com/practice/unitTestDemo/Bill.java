package com.practice.unitTestDemo;

public class Bill {
    private double taxPercent;
    private double taxAmount;
    private double totalAmount;

    public Bill(double taxPercent, double taxAmount, double totalAmount) {
        this.taxPercent = taxPercent;
        this.taxAmount = taxAmount;
        this.totalAmount = totalAmount;
    }

    public double getTaxPercent() {
        return taxPercent;
    }

    public double getTaxAmount() {
        return taxAmount;
    }

    public double getTotalAmount() {
        return totalAmount;
    }
}
