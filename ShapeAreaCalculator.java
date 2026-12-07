
import java.util.Scanner;

class Shape {

    double area() {
        return 0;
    }
}

class Circle extends Shape {

    private double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
        return 3.14 * radius * radius;
    }
}

class Rectangle extends Shape {

    private double length;
    private double width;

    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    double area() {
        return length * width;
    }
}

class Triangle extends Shape {

    private double base;
    private double height;

    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    double area() {
        return 0.5 * base * height;
    }
}

public class ShapeAreaCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Circle");
        System.out.println("2. Rectangle");
        System.out.println("3. Triangle");

        System.out.print("Choose Shape: ");
        int choice = sc.nextInt();

        Shape shape = null;

        switch (choice) {

            case 1:
                System.out.print("Enter Circle Radius: ");
                double radius = sc.nextDouble();

                shape = new Circle(radius);
                break;

            case 2:
                System.out.print("Enter Rectangle Length: ");
                double length = sc.nextDouble();

                System.out.print("Enter Rectangle Width: ");
                double width = sc.nextDouble();

                shape = new Rectangle(length, width);
                break;

            case 3:
                System.out.print("Enter Triangle Base: ");
                double base = sc.nextDouble();

                System.out.print("Enter Triangle Height: ");
                double height = sc.nextDouble();

                shape = new Triangle(base, height);
                break;

            default:
                System.out.println("Invalid Shape");
                sc.close();
                return;
        }

        System.out.println("Area: " + shape.area());

        sc.close();
    }
}
