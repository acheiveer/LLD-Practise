package org.PaymentProcessing;

public class PaymentFactory {
    public static PaymentStrategy getPaymentStrategy(String type){
        return switch (type.toUpperCase()){
            case "UPI" -> new UPIPayment();
            case "CREDIT CARD" -> new CreditCardPayment();
            case "PAYPAL" -> new PayPalPayment();
            default -> throw new IllegalArgumentException(type + " payment method is not available at the moment");
        };
    }
}
