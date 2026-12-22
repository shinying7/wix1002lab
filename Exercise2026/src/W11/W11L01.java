package W11;

import java.util.Scanner;

class Shape {
    protected static Scanner input = new Scanner(System.in);   // one Scanner shared by all shapes
    private String name;
    private double perimeter;
    private double area;

    public Shape(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public double getPerimeter() {
        return perimeter;
    }

    public double getArea() {
        return area;
    }

    public void setPerimeter(double perimeter) {
        this.perimeter = perimeter;
    }

    public void setArea(double area) {
        this.area = area;
    }

    public void display() {
        System.out.println("Shape     : " + name);
        System.out.printf("Perimeter : %.2f\n", perimeter);
        System.out.printf("Area      : %.2f\n", area);
    }
}

class Rectangle extends Shape {
    private double length;
    private double width;

    public Rectangle() {
        super("Rectangle");
    }

    public void input() {
        System.out.print("Enter the length of the rectangle: ");
        length = input.nextDouble();
        System.out.print("Enter the width of the rectangle: ");
        width = input.nextDouble();
    }

    public void compute() {
        setPerimeter(2 * (length + width));
        setArea(length * width);
    }
}

class Square extends Shape {
    private double side;

    public Square() {
        super("Square");
    }

    public void input() {
        System.out.print("Enter the side length of the square: ");
        side = input.nextDouble();
    }

    public void compute() {
        setPerimeter(4 * side);
        setArea(side * side);
    }
}

class Circle extends Shape {
    private double diameter;

    public Circle() {
        super("Circle");
    }

    public void input() {
        System.out.print("Enter the diameter of the circle: ");
        diameter = input.nextDouble();
    }

    public void compute() {
        double radius = diameter / 2;
        setPerimeter(Math.PI * diameter);
        setArea(Math.PI * radius * radius);
    }
}

// Tester class
public class W11L01 {
    public static void main(String[] args) {
        Rectangle r = new Rectangle();
        r.input();
        r.compute();

        Square s = new Square();
        s.input();
        s.compute();

        Circle c = new Circle();
        c.input();
        c.compute();

        System.out.println();
        r.display();
        System.out.println();
        s.display();
        System.out.println();
        c.display();
    }
}
