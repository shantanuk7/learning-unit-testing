package com.practice.unitTestDemo;

public enum Category {

    FOOD(5),
    COSMETICS(30),
    ELECTRONICS(18);

    private final double taxPercent;

    Category(double taxPercent) {
        this.taxPercent = taxPercent;
    }

    public double getTaxPercent() {
        return taxPercent;
    }
}
