package org.DiscountProduct;

public final class Product {
    private final int id;
    private final String name;
    private final double price;

    public Product(int id, String name, double price){
        if(price<0) throw new IllegalArgumentException("Price can't be negative");
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public String getName(){
        return name;
    }
    public double getPrice(){
        return price;
    }
//    public void applyDiscount(DiscountStrategy strategy){
//        this.price = strategy.applyDiscount(this.price);
//    }

    // Returns a new Product with the discounted price instead of mutating the current one
    public Product applyDiscount(DiscountStrategy startegy){
        double newPrice = startegy.applyDiscount(this.price);
        return new Product(this.id, this.name, newPrice);
    }

    @Override
    public String toString(){
        return "Product{" +

                "id=" + id +
                ", name='" + name + "'" +
                ", price=" + price +
                "}";
    }
}
