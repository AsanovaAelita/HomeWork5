package org.example.inheritance;

public abstract class VehicleSecond {
    protected String make;
    protected String model;
    protected int year;
    protected String fuelType;

    public VehicleSecond(String make, String model, int year, String fuelType) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.fuelType = fuelType;
    }

    public abstract double calculateFuelEfficiency();
    public abstract double distanceTraveled(double hours);
    public abstract double maxSpeed();

    public void displayInfo() {
        System.out.println(year + " " + make + " " + model + " (" + fuelType + ")");
    }
}
