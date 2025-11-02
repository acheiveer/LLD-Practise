package org.PaymentProcessing;

public class Main {
    public static void main(String[] args) {
//        PaymentProcessor method1 = new PaymentProcessor("Credit card", 100.0);
//        method1.pay();
//        PaymentProcessor method2 = new PaymentProcessor("paypal", 1000.0);
//        method2.pay();
//        PaymentProcessor method3 = new PaymentProcessor("cash", 1000.0);
//        method3.pay();

        PaymentProcessor paymentProcessor1 = new PaymentProcessor(5000.0, new CreditCardPayment());
        paymentProcessor1.pay();
        PaymentProcessor paymentProcessor2 = new PaymentProcessor(10000.0, new UPIPayment());
        paymentProcessor2.pay();
        PaymentProcessor paymentProcessor3 = new PaymentProcessor(3000.0, new PayPalPayment());
        paymentProcessor3.pay();

        paymentProcessor3.setStrategy(new UPIPayment());
        paymentProcessor3.pay();

        PaymentStrategy upiPay = PaymentFactory.getPaymentStrategy("wallet");
        PaymentProcessor paymentProcessor4 = new PaymentProcessor(20000.0 , upiPay);
        paymentProcessor4.pay();

    }
}
