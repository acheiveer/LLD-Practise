package org.SOLID_Principles.OCP;

public class VIPCustomer implements Customer{
    @Override
    public double getDiscount(double amount){
        return amount * 0.20;
    }
    @Override
    public String getType(){
        return "VIP";
    }
}
