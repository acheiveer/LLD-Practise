package org.Cart;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    private List<Product> products = new ArrayList<>();

    public void addProduct(Product product){
        products.add(product);
    }
    public void removeProductById(int id){
        products.removeIf(p -> p.getId() == id);
    }
    public double getTotalPrice(){
        return products.stream().mapToDouble(Product::getPrice).sum();
    }
    public double getTotalPriceAfterDiscount(DiscountStrategy strategy){
        double total = getTotalPrice();
        return strategy.applyDiscount(total);
    }
    public void displayCart(){
        for(Product p:products){
            System.out.println(p.getName() + " - $" + p.getPrice());
        }
    }
}
