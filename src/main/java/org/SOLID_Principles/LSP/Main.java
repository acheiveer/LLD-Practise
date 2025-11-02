package org.SOLID_Principles.LSP;

public class Main {
    public static void makeFlyableFly(Flyable flyable){
        flyable.fly();
    }
    public static void makeBirdEat(Bird bird){
        bird.eat();
        bird.makeSound();
    }
    public static void main(String[] args) {
        Bird sparrow = new Sparrow();
        Bird eagle = new Eagle();
        Bird penguin = new Penguin();

        // All birds can eat - LSP satisfied
        System.out.println("=== All birds eating ===");
        makeBirdEat(sparrow);
        makeBirdEat(eagle);
        makeBirdEat(penguin);

        // Only flying birds can fly - type-safe
        System.out.println("\n=== Flying birds only ===");
        makeFlyableFly((Flyable) sparrow);
        makeFlyableFly((Flyable) eagle);
        // makeFlyableFly(penguin); // Compile error - penguin is not Flyable!

        // Penguin-specific behavior
        System.out.println("\n=== Penguin swimming ===");
        ((Penguin) penguin).swim();

    }
}
