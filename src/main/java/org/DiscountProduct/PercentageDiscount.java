package org.DiscountProduct;

public class PercentageDiscount implements DiscountStrategy{
    private double percent;
    public PercentageDiscount(double percent){
        this.percent=percent;
    }

    @Override
    public double applyDiscount(double price){
        double discount = percent / 100.0;
        return price - (price*discount);
    }
}
