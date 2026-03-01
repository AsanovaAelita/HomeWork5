package org.example.polymorphism;

public class Bicycle extends Vehicle{
    public void speedUp() {
        speed += 3;
        System.out.println("Bicycle speed: " + speed + " km/h");
    }
}
