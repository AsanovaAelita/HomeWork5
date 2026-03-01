package org.example.polymorphism;

public class CircleFourth extends ShapeFourth{
    private double radius;

    public CircleFourth(double radius) {
        this.radius = radius;
    }

    @Override
    public void draw() {
        System.out.println("Drawing a Circle");
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}
