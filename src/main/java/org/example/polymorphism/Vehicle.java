package org.example.polymorphism;

public class Vehicle {
    protected int speed;

    public Vehicle() {
        this.speed = 0;
    }

    public void speedUp() {
        speed += 1;
        System.out.println("Vehicle speed: " + speed + " km/h");
    }
}
