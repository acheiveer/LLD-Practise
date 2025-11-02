package org.PaymentProcessing;

public class PaymentProcessor {
//    private String type;
    private double amount;
    private PaymentStrategy strategy;

    PaymentProcessor(double amount, PaymentStrategy strategy){
        this.amount=amount;
        this.strategy = strategy;
    }

    // it violates OCP SRP of SOLID. If you want to add “WalletPayment”, you must modify pay() method.
    // PaymentProcessor is holding data (type, amount) and doing logic to choose the payment method.
//    public void pay(){
//        switch (type.toUpperCase()){
//            case "PAYPAL" -> System.out.println("Payment of " + amount +  " done via PayPal");
//            case "CREDIT CARD" -> System.out.println("Payment of " + amount +  " done via Credit Card");
//            case "UPI" -> System.out.println("Payment of " + amount +  " done via UPI");
//            default -> throw new IllegalArgumentException("Payment type " + type +  " is not available");
//        }
//
//    }

    public void pay(){
        strategy.pay(this.amount);
    }
    public void setStrategy(PaymentStrategy strategy){
        this.strategy=strategy;
    }


}
