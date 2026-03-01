package org.example.polymorphism;

public class TriangleThird extends ShapeThird{
    private double base;
    private double height;

    public TriangleThird(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    public void draw() {
        System.out.println("Drawing a Triangle");
    }

    @Override
    public double calculateArea() {
        return 0.5 * base * height;
    }
}
