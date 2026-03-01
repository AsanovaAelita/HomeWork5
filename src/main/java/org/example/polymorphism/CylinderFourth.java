package org.example.polymorphism;

public class CylinderFourth extends ShapeFourth{
    private double radius;
    private double height;

    public CylinderFourth(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }

    @Override
    public void draw() {
        System.out.println("Drawing a Cylinder");
    }

    @Override
    public double calculateArea() {
        return 2 * Math.PI * radius * (radius + height);
    }
}
