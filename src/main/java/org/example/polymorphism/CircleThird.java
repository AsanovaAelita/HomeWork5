package org.example.polymorphism;

public class CircleThird extends ShapeThird{
    private double radius;

    public CircleThird(double radius) {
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
