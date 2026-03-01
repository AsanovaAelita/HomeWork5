package org.example.polymorphism;

public class Car extends Vehicle{
    public void speedUp() {
        speed += 10;
        System.out.println("Car speed: " + speed + " km/h");
    }
}
