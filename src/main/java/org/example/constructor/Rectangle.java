package org.example.constructor;

public class Rectangle {
    private double length;
    private double width;


    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }


    public Rectangle(Rectangle other) {
        this.length = other.length;
        this.width = other.width;
    }


    public double getLength() {
        return length;
    }

    public double getWidth() {
        return width;
    }
}
