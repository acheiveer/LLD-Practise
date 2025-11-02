package org.SOLID_Principles.LSP;

public class Eagle extends Bird implements Flyable {
    @Override
    public void eat() {
        System.out.println("Eagle is eating prey");
    }

    @Override
    public void makeSound() {
        System.out.println("Eagle: Screech!");
    }

    @Override
    public void fly() {
        System.out.println("Eagle is soaring in the sky!");
    }
}

