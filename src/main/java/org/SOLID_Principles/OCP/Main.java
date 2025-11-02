package org.SOLID_Principles.OCP;

public class Main {
    public static void main(String[] args) {
        DiscountCalculator calculator = new DiscountCalculator();
        Customer regular = new RegularCustomer();
        Customer premium = new PremiumCustomer();
        Customer vip = new VIPCustomer();


        double amount = 100;

        System.out.println(regular.getType() + " discount: " + calculator.calculateDiscount(regular, amount));
        System.out.println(premium.getType() + " discount: " + calculator.calculateDiscount(premium, amount));
        System.out.println(vip.getType() + " discount: " + calculator.calculateDiscount(vip, amount));

        System.out.println("\nFinal prices:");
        System.out.println(regular.getType() + ": " + calculator.calculateFinalPrice(regular, amount));
        System.out.println(premium.getType() + ": " + calculator.calculateFinalPrice(premium, amount));
        System.out.println(vip.getType() + ": " + calculator.calculateFinalPrice(vip, amount));
    }
}
