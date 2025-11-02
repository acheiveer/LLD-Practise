package org.SOLID_Principles.OCP;

public class RegularCustomer implements Customer{
    @Override
    public double getDiscount(double amount){
        return 0; // No Discount
    }
    @Override
    public String getType(){
        return "Regular";
    }
}
