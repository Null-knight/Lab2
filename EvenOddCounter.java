import java.util.Scanner;

public class EvenOddCounter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int evenCount = 0, oddCount = 0;

        System.out.println("Enter 10 numbers:");

        for(int i = 1; i <= 10; i++) {
            System.out.print("Number " + i + ": ");
            int num = scanner.nextInt();

            if(num % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }

        System.out.println("\nNumber of even numbers: " + evenCount);
        System.out.println("Number of odd numbers: " + oddCount);
        scanner.close();
    }
}