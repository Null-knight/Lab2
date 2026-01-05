import java.util.Scanner;

class Student {
    int roll;
    String name;
    double cgpa;
}

public class StudentManager {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        Student[] students = new Student[n];

        // Input student details
        for(int i = 0; i < n; i++) {
            students[i] = new Student();

            System.out.println("\nEnter details for student " + (i+1) + ":");
            System.out.print("Roll No: ");
            students[i].roll = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            System.out.print("Name: ");
            students[i].name = scanner.nextLine();

            System.out.print("CGPA: ");
            students[i].cgpa = scanner.nextDouble();
        }

        // Display all student details
        System.out.println("\n=== Student Details ===");
        for(int i = 0; i < n; i++) {
            System.out.println("Roll: " + students[i].roll +
                    ", Name: " + students[i].name +
                    ", CGPA: " + students[i].cgpa);
        }

        // Find student with lowest CGPA
        int lowestIndex = 0;
        for(int i = 1; i < n; i++) {
            if(students[i].cgpa < students[lowestIndex].cgpa) {
                lowestIndex = i;
            }
        }

        System.out.println("\nStudent with lowest CGPA: " + students[lowestIndex].name);
        scanner.close();
    }
}