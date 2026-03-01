package org.example.inheritance;

public class CircleShape2  extends ShapeSecond{
    private double radius;

    public CircleShape2(double radius) {
        this.radius = radius;
    }

    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    public double getArea() {
        return Math.PI * radius * radius;
    }
}
