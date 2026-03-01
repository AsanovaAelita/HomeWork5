package org.example.polymorphism;

public class PantheraSecond extends AnimalSecond{
    @Override
    public void move() {
        System.out.println("The panther runs swiftly");
    }

    @Override
    public void makeSound() {
        System.out.println("The panther roars");
    }
}
