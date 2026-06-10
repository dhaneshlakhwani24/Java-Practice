// Login System with Limited Attempts

// Concepts used:
// Loop --> if–else
// break

// Question:
// Create a login system that:
// Allows only 3 attempts
// If username & password are correct → login success
// If wrong → try again
// After 3 failures → account blocked

import java.util.Scanner;
public class practice3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String correctUsername = "admin";
        String correctPassword = "1234";

        int attempts = 3;

        while (attempts > 0) {
            System.out.print("Enter Username: ");
            String username = sc.next();

            System.out.print("Enter Password: ");
            String password = sc.next();

            if (username.equals(correctUsername) && password.equals(correctPassword)) {
                System.out.println("Login successful!");
                break;
            } else {
                attempts--;
                System.out.println("Wrong credentials. Attempts left: " + attempts);
            }
        }

        if (attempts == 0) {
            System.out.println("Account blocked due to 3 failed attempts.");
        }
        sc.close();
    }
}
