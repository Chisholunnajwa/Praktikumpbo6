/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package inheritance;

/**
 *
 * @author Chisholunnajwa
 */
    // Abstract class
abstract class Shape {
    public abstract double area();
}

class Triangle extends Shape {
    private double base;
    private double height;

    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    public double area() {
        return 0.5 * base * height;
    }
}

class Rectangle extends Shape {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public double area() {
        return width * height;
    }
}

class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
}

public class MainShape {
    public static void main(String[] args) {
        Shape[] shapes = {
            new Triangle(10, 6),
            new Rectangle(8, 4),
            new Circle(5)
        };

        System.out.println("=== Luas Setiap Bentuk ===");
        for (Shape s : shapes) {
            System.out.println(s.getClass().getSimpleName() + " -> Luas: " + String.format("%.2f", s.area()));
        }

        double totalArea = 0;
        for (Shape s : shapes) {
            totalArea += s.area();
        }

        System.out.println("\n=== Total Luas Semua Bentuk ===");
        System.out.println("Total: " + String.format("%.2f", totalArea));
    }
}