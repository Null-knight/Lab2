import java.util.Scanner;

class Rectangle {
    double length, breadth;

    // Method to read values
    void read() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter length: ");
        length = scanner.nextDouble();
        System.out.print("Enter breadth: ");
        breadth = scanner.nextDouble();
    }

    // Method to calculate area
    double calculateArea() {
        return length * breadth;
    }

    // Method to calculate perimeter
    double calculatePerimeter() {
        return 2 * (length + breadth);
    }

    // Method to display results
    void display() {
        System.out.println("Area of Rectangle: " + calculateArea());
        System.out.println("Perimeter of Rectangle: " + calculatePerimeter());
    }
}

public class RectangleDemo {
    public static void main(String[] args) {
        Rectangle rect = new Rectangle();
        rect.read();
        rect.display();
    }
}