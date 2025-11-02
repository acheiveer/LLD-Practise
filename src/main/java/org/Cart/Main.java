package org.Cart;

public class Main {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();

        cart.addProduct(new Product(1, "iPhone", 100.0));
        cart.addProduct(new Product(2, "Samsung", 200.0));
        cart.addProduct(new Product(3, "Vivo", 400.0));

        cart.displayCart();
        System.out.println("Total Price = " + cart.getTotalPrice());
        System.out.println("Total after 10% discount = " + cart.getTotalPriceAfterDiscount(new PercentageDiscount(10)));
        System.out.println("Total after flat 50 rupees discount = " + cart.getTotalPriceAfterDiscount(new FlatDiscount(50)));
    }
}
