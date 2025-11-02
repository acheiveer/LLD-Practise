package org.SOLID_Principles.LSP;

public class Penguin extends Bird{
    @Override
    public void eat() {
        System.out.println("Penguin is eating fish");
    }

    @Override
    public void makeSound() {
        System.out.println("Penguin: Squawk!");
    }

    public void swim() {
        System.out.println("Penguin is swimming!");
    }
}
