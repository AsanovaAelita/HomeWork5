package org.example.constructor;

public class Car {
    private String make;
    private String model;
    private int year;


    public Car(String make, String model, int year) {


        if (make == null || make.isEmpty()) {
            this.make = "Unknown Make";
        } else {
            this.make = make;
        }

        if (model == null || model.isEmpty()) {
            this.model = "Unknown Model";
        } else {
            this.model = model;
        }

        if (year <= 0) {
            this.year = 2000; // default year
        } else {
            this.year = year;
        }
    }


    public String getMake() {
        return make;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }
}