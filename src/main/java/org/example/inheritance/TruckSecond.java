package org.example.inheritance;

public class TruckSecond  extends VehicleSecond{
    private double loadCapacity;

    public TruckSecond(String make, String model, int year, String fuelType, double loadCapacity) {
        super(make, model, year, fuelType);
        this.loadCapacity = loadCapacity;
    }

    public double calculateFuelEfficiency() {
        return 5.0 - (loadCapacity * 0.5);
    }

    public double distanceTraveled(double hours) {
        return maxSpeed() * hours;
    }

    public double maxSpeed() {
        return 120 - (loadCapacity * 2);
    }
}
