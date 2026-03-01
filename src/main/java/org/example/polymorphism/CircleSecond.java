package org.example.polymorphism;

public class CircleSecond extends ShapeSecond{
    private double radius;

    public CircleSecond(double radius) {
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }
}
