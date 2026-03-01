package org.example.polymorphism;

public class TigerThird extends AnimalThird{
    @Override
    public void eat() {
        System.out.println("Tiger eats deer");
    }

    @Override
    public void sound() {
        System.out.println("Tiger growls");
    }

}
