package org.Cart;

public class FlatDiscount implements DiscountStrategy{
    private double flatPrice;
    public FlatDiscount(double flatPrice){
        this.flatPrice = flatPrice;
    }
    @Override
    public double applyDiscount(double price){
        return Math.max(0, price-flatPrice);
    }
}
