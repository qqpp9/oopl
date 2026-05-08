import java.util.Scanner;


interface Shape {
    
    double calculateArea();
}

class Rectangle implements Shape {
    private double length;
    private double width;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    public double calculateArea() {
        return length * width;
    }
}

class Circle implements Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

public class InterfacePolymorphism {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
   
        Shape shapeRef;

        System.out.println("=== Shape Area Calculator (Interfaces & Polymorphism) ===");

        System.out.println("\n--- Rectangle Configuration ---");
        System.out.print("Enter Length: ");
        double l = sc.nextDouble();
        System.out.print("Enter Width: ");
        double w = sc.nextDouble();

        shapeRef = new Rectangle(l, w);
        System.out.printf("Calculated Rectangle Area: %.2f\n", shapeRef.calculateArea());

        System.out.println("\n--- Circle Configuration ---");
        System.out.print("Enter Radius: ");
        double r = sc.nextDouble();

        shapeRef = new Circle(r);
        System.out.printf("Calculated Circle Area: %.2f\n", shapeRef.calculateArea());

        System.out.println("\n-------------------------------------------------------");
        System.out.println("Polymorphism demonstrated: One reference, multiple forms.");
        
        sc.close();
    }
}