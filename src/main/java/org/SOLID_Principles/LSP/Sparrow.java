package org.SOLID_Principles.LSP;

public class Sparrow extends Bird implements Flyable{
    @Override
    public void eat(){
        System.out.println("Sparrow is eating Seeds");
    }
    @Override
    public void makeSound(){
        System.out.println("Sparrow: Chirp chirp!");
    }
    @Override
    public void fly(){
        System.out.println("Sparrow is flying high");
    }
}
