package org.example.polymorphism;

public class MotorcycleSecond extends VehicleSecond{
    @Override
    public void startEngine() {
        System.out.println("Motorcycle engine starts with a button");
    }

    @Override
    public void stopEngine() {
        System.out.println("Motorcycle engine stops with a button");
    }
}
