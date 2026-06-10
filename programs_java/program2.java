// ATM Machine Console App

import java.util.Scanner;

public class program2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ATM atm = new ATM();

        System.out.print("Enter PIN: ");
        int enteredPin = sc.nextInt();

        if (!atm.verifyPIN(enteredPin)) {
            System.out.println("Invalid PIN!");
            return;
        }

        BankOperations ops = atm;   

        while (true) {

            System.out.println("\n1. Withdraw");
            System.out.println("2. Deposit");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Amount: ");
                    ops.withdraw(sc.nextDouble());
                    break;

                case 2:
                    System.out.print("Enter Amount: ");
                    ops.deposit(sc.nextDouble());
                    break;

                case 3:
                    ops.checkBalance();
                    break;

                case 4:
                    System.out.println("Thank You!");
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}

interface BankOperations {
    void withdraw(double amount);
    void deposit(double amount);
    void checkBalance();
}

class ATM implements BankOperations {

    private double balance = 1000;   
    private int pin = 1234;

    boolean verifyPIN(int enteredPin) {
        return enteredPin == pin;
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Please collect cash: " + amount);
        } else {
            System.out.println("Insufficient Balance!");
        }
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Amount Deposited: " + amount);
    }

    public void checkBalance() {
        System.out.println("Balance: " + balance);
    }
}