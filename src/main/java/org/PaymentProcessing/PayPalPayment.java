package org.PaymentProcessing;

public class PayPalPayment implements PaymentStrategy{
    @Override
    public void pay(double amount){
        System.out.println("Payment of " + amount + " done by paypal method");
    }
}
