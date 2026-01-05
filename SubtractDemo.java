class Calculator {
    // Subtract two integers
    void subtract(int a, int b) {
        System.out.println("Subtracting integers: " + a + " - " + b + " = " + (a - b));
    }

    // Subtract three integers
    void subtract(int a, int b, int c) {
        System.out.println("Subtracting three integers: " + a + " - " + b + " - " + c +
                " = " + (a - b - c));
    }

    // Subtract two doubles
    void subtract(double a, double b) {
        System.out.println("Subtracting doubles: " + a + " - " + b + " = " + (a - b));
    }

    // Subtract from 100
    void subtract(int a) {
        System.out.println("Subtracting from 100: 100 - " + a + " = " + (100 - a));
    }
}

public class SubtractDemo {
    public static void main(String[] args) {
        Calculator calc = new Calculator();

        // Using different subtract methods
        calc.subtract(20, 5);
        calc.subtract(50, 10, 5);
        calc.subtract(15.5, 3.2);
        calc.subtract(25);
    }
}