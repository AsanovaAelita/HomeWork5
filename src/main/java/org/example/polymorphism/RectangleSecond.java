package org.example.polymorphism;

public class RectangleSecond extends ShapeSecond {
    private double width;
    private double height;

    public RectangleSecond(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public double getArea() {
        return width * height;
    }

    @Override
    public double getPerimeter() {
        return 2 * (width + height);
    }
}
