package org.example.polymorphism;

public class LionThird extends AnimalThird{
    @Override
    public void eat() {
        System.out.println("Lion eats meat");
    }

    @Override
    public void sound() {
        System.out.println("Lion roars");
    }
}
