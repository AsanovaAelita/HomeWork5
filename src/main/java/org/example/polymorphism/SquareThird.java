package org.example.polymorphism;

public class SquareThird extends ShapeThird{
    private double side;

    public SquareThird(double side) {
        this.side = side;
    }

    @Override
    public void draw() {
        System.out.println("Drawing a Square");
    }

    @Override
    public double calculateArea() {
        return side * side;
    }
}
