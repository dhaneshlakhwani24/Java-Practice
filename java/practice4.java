//Student Result Management

// Concepts used:
// Functions
// Conditional statements
// Strings

// Question:
// Create a program that:
// Takes student name and marks
// Uses functions to calculate:
// Total --> Percentage --> Grade
// Displays result using if–else ladder

import java.util.Scanner;
public class practice4 {
    //total marks
    static int calculateTotal(int m1, int m2, int m3) {
        return m1 + m2 + m3;
    }
    //percentage
    static double calculatePercentage(int total) {
        return total / 3.0;
    }
    //grade
    static String calculateGrade(double percentage) {
        if (percentage >= 75)
            return "A";
        else if (percentage >= 60)
            return "B";
        else if (percentage >= 45)
            return "C";
        else
            return "Fail";
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();
        System.out.print("Enter marks of 3 subjects: ");
        int m1 = sc.nextInt();
        int m2 = sc.nextInt();
        int m3 = sc.nextInt();
        int total = calculateTotal(m1, m2, m3);
        double percentage = calculatePercentage(total);
        String grade = calculateGrade(percentage);

        System.out.println("\n--- Student Result ---");
        System.out.println("Name: " + name);
        System.out.println("Total Marks: " + total);
        System.out.println("Percentage: " + percentage + "%");
        System.out.println("Grade: " + grade);
        sc.close();
    }
}
