package org.DiscountProduct;

public class Main {
    public static void main(String[] args) {
        Product prod1 = new Product(1, "iphone", 200.0);
        Product prod2 = new Product(2, "Samsung", 500.0);

        Product discountedProd1 = prod1.applyDiscount(new PercentageDiscount(20));
        Product discountedProd2 = prod2.applyDiscount(new FlatDiscount(100));

//        System.out.println(prod1);
//        System.out.println(prod2);

        System.out.println("Original Product 1: " + prod1);
        System.out.println("Discounted Product 1: " + discountedProd1);
        System.out.println("Original Product 2: " + prod2);
        System.out.println("Discounted Product 2: " + discountedProd2);
    }
}
