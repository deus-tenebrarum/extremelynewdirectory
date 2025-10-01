package org.example;

public class Triangle extends GeometricObject {
    private double side1;
    private double side2;
    private double side3;

    public Triangle() {
        super();
        this.side1 = 1.0;
        this.side2 = 1.0;
        this.side3 = 1.0;
    }

    public Triangle(double side1, double side2, double side3) {
        super();
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
    }

    public Triangle(double side1, double side2, double side3, String color, boolean filled) {
        super(color, filled);
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
    }

    public double getSide1() {
        return side1;
    }

    public double getSide2() {
        return side2;
    }

    public double getSide3() {
        return side3;
    }

    public void setSide1(double side1) {
        this.side1 = side1;
    }

    public void setSide2(double side2) {
        this.side2 = side2;
    }

    public void setSide3(double side3) {
        this.side3 = side3;
    }

    public double getArea() {
        double s = getPerimeter() / 2;
        return Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));
    }

    public double getPerimeter() {
        return side1 + side2 + side3;
    }

    public boolean isRightTriangle() {
        double a = side1, b = side2, c = side3;
        return Math.abs(a*a + b*b - c*c) < 1e-10 ||
                Math.abs(a*a + c*c - b*b) < 1e-10 ||
                Math.abs(b*b + c*c - a*a) < 1e-10;
    }

    public boolean isEquilateral() {
        return Math.abs(side1 - side2) < 1e-10 &&
                Math.abs(side2 - side3) < 1e-10;
    }

    public boolean isIsosceles() {
        return Math.abs(side1 - side2) < 1e-10 ||
                Math.abs(side2 - side3) < 1e-10 ||
                Math.abs(side1 - side3) < 1e-10;
    }

    @Override
    public String toString() {
        return "Triangle[side1=" + side1 +
                ", side2=" + side2 +
                ", side3=" + side3 +
                ", color=" + getColor() +
                ", filled=" + isFilled() +
                ", dateCreated=" + getDateCreated() + "]";
    }
}