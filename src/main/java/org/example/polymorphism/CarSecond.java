package org.example.polymorphism;

public class CarSecond  extends VehicleSecond{
    @Override
    public void startEngine() {
        System.out.println("Car engine starts with a key");
    }

    @Override
    public void stopEngine() {
        System.out.println("Car engine stops with a key");
    }
}
