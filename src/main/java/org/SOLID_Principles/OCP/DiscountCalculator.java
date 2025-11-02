package org.SOLID_Principles.OCP;

public class DiscountCalculator {
    public double calculateDiscount(Customer customer, double amount){
        return customer.getDiscount(amount);
    }

    public double calculateFinalPrice(Customer customer, double amount){
        double discount = customer.getDiscount(amount);
        return amount - discount;
    }
}
