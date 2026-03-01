package org.example.inheritance;

public class MotorcycleSecond extends VehicleSecond{
    private boolean hasSidecar;

    public MotorcycleSecond(String make, String model, int year, String fuelType, boolean hasSidecar) {
        super(make, model, year, fuelType);
        this.hasSidecar = hasSidecar;
    }

    public double calculateFuelEfficiency() {
        return hasSidecar ? 20 * 0.8 : 20;
    }

    public double distanceTraveled(double hours) {
        return maxSpeed() * hours;
    }

    public double maxSpeed() {
        return hasSidecar ? 150 * 0.9 : 150;
    }
}

