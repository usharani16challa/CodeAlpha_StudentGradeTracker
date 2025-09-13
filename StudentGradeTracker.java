import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    double grade;

    Student(String name, double grade) {
        this.name = name;
        this.grade = grade;
    }
}

public class StudentGradeTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.println("=== Student Grade Tracker ===");
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        for (int i = 0; i < n; i++) {
            System.out.print("Enter name of student " + (i + 1) + ": ");
            String name = sc.nextLine();

            double grade;
            while (true) {
                System.out.print("Enter grade for " + name + " (0-100): ");
                grade = sc.nextDouble();
                sc.nextLine(); // consume newline
                if (grade >= 0 && grade <= 100) break;
                System.out.println("Invalid grade! Please enter a value between 0 and 100.");
            }

            students.add(new Student(name, grade));
        }

        // Calculate average, highest, and lowest
        double total = 0, highest = -1, lowest = 101;
        String highestStudent = "", lowestStudent = "";

        for (Student s : students) {
            total += s.grade;
            if (s.grade > highest) {
                highest = s.grade;
                highestStudent = s.name;
            }
            if (s.grade < lowest) {
                lowest = s.grade;
                lowestStudent = s.name;
            }
        }

        double average = total / students.size();

        // Display summary
        System.out.println("\n=== Summary Report ===");
        System.out.printf("Average Grade: %.2f\n", average);
        System.out.println("Highest Grade: " + highest + " (by " + highestStudent + ")");
        System.out.println("Lowest Grade : " + lowest + " (by " + lowestStudent + ")");
        System.out.println("\nDetailed Student Report:");
        for (Student s : students) {
            System.out.println("- " + s.name + ": " + s.grade);
        }

        sc.close();
    }
}