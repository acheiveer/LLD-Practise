package org.PaymentProcessing;

public class CreditCardPayment implements PaymentStrategy{
    @Override
    public void pay(double amount){
        System.out.println("Payment of " + amount + " done by Credit Card method");
    }
}
