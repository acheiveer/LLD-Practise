package org.DiscountProduct;

public class FlatDiscount implements DiscountStrategy{
    private double amount;

    public FlatDiscount(double amount){
        this.amount = amount;
    }

    @Override
    public double applyDiscount(double price){
        return Math.max(0, price - amount);
    }
}
