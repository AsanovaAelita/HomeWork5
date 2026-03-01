package org.example.polymorphism;

public class PantherThird extends AnimalThird{
    @Override
    public void eat() {
        System.out.println("Panther eats small animals");
    }

    @Override
    public void sound() {
        System.out.println("Panther screeches");
    }
}
