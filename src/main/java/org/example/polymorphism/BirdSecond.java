package org.example.polymorphism;

public class BirdSecond extends AnimalSecond{
    @Override
    public void move() {
        System.out.println("The bird flies in the sky");
    }

    @Override
    public void makeSound() {
        System.out.println("The bird chirps");
    }
}
