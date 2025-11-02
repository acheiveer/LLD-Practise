package org.PaymentProcessing;

public class UPIPayment implements PaymentStrategy{
    @Override
    public void pay(double amount){
        System.out.println("Payment of " + amount + " done by UPI method");
    }
}
