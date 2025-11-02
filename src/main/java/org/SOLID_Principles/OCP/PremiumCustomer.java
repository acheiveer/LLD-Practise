package org.SOLID_Principles.OCP;

public class PremiumCustomer implements Customer{
    @Override
    public double getDiscount(double amount){
        return amount * 0.10;
    }
    @Override
    public String getType(){
        return "Premium";
    }
}