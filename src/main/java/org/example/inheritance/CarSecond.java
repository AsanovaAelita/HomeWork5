package org.example.inheritance;

public class CarSecond  extends VehicleSecond{
    private int passengerCount;

    public CarSecond(String make, String model, int year, String fuelType, int passengerCount) {
        super(make, model, year, fuelType);
        this.passengerCount = passengerCount;
    }

    public double calculateFuelEfficiency() {
        return 15 - (passengerCount * 0.5);
    }

    public double distanceTraveled(double hours) {
        return maxSpeed() * hours;
    }

    public double maxSpeed() {
        return 180 - (passengerCount * 2);
    }

}
