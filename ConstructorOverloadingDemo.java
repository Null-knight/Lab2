import java.util.Scanner;

class RectangleArea {
    double length, breadth;

    // Default constructor
    RectangleArea() {
        length = 0;
        breadth = 0;
        System.out.println("Default constructor called - values set to 0");
    }

    // Parameterized constructor
    RectangleArea(double l, double b) {
        length = l;
        breadth = b;
        System.out.println("Parameterized constructor called");
    }

    // Method to calculate area
    double calculateArea() {
        return length * breadth;
    }

    // Method to display area
    void displayArea() {
        System.out.println("Length: " + length + ", Breadth: " + breadth);
        System.out.println("Area of rectangle: " + calculateArea());
    }
}

public class ConstructorOverloadingDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Using default constructor
        System.out.println("=== Using Default Constructor ===");
        RectangleArea rect1 = new RectangleArea();
        rect1.displayArea();

        // Using parameterized constructor
        System.out.println("\n=== Using Parameterized Constructor ===");
        System.out.print("Enter length: ");
        double l = scanner.nextDouble();
        System.out.print("Enter breadth: ");
        double b = scanner.nextDouble();

        RectangleArea rect2 = new RectangleArea(l, b);
        rect2.displayArea();

        scanner.close();
    }
}