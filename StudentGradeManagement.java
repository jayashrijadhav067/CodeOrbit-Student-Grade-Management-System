
import java.util.Scanner;

public class StudentGradeManagement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== STUDENT GRADE MANAGEMENT SYSTEM =====");

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid number of students!");
            sc.close();
            return;
        }

        String[] names = new String[n];
        double[] marks = new double[n];

        double total = 0;
        double highest = -1;
        double lowest = 101;

        int highIndex = 0;
        int lowIndex = 0;

        for (int i = 0; i < n; i++) {

            System.out.println("\nStudent " + (i + 1));

            System.out.print("Enter student name: ");
            names[i] = sc.next();

            System.out.print("Enter marks (0-100): ");
            marks[i] = sc.nextDouble();

            if (marks[i] < 0 || marks[i] > 100) {
                System.out.println("Invalid marks! Enter 0 to 100.");
                i--;
                continue;
            }

            total = total + marks[i];

            if (marks[i] > highest) {
                highest = marks[i];
                highIndex = i;
            }

            if (marks[i] < lowest) {
                lowest = marks[i];
                lowIndex = i;
            }
        }

        double average = total / n;

        System.out.println("\n===== STUDENT REPORT =====");

        for (int i = 0; i < n; i++) {
            System.out.println(
                names[i] + " : " + marks[i] + " marks"
            );
        }

        System.out.println("\nAverage Marks: " + average);
        System.out.println("Highest Marks: " + highest);
        System.out.println("Top Student: " + names[highIndex]);
        System.out.println("Lowest Marks: " + lowest);
        System.out.println("Lowest Student: " + names[lowIndex]);

        System.out.println("\n===== REPORT COMPLETED =====");

        sc.close();
    }
}
