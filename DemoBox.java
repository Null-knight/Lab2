import java.util.Scanner;

// Box class
class Box {
    double length, width, height;

    // Method to calculate volume
    double volume() {
        return length * width * height;
    }
}

// Main application class
public class DemoBox {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Box box1 = new Box();

        // Input dimensions
        System.out.print("Enter length: ");
        box1.length = scanner.nextDouble();

        System.out.print("Enter width: ");
        box1.width = scanner.nextDouble();

        System.out.print("Enter height: ");
        box1.height = scanner.nextDouble();

        // Calculate and display volume
        double volume = box1.volume();
        System.out.println("Volume of the box: " + volume);

        scanner.close();
    }
}