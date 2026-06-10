//bankAccountConsoleApplication
// Interface - Account
// Encapsulation - private balance
// Polymorphism - Account reference
// Abstraction - Logic hidden inside classes

import java.util.Scanner;

interface Account {
    void deposit(double amount);
    void withdraw(double amount);
    void checkBalance();
}

class SavingsAccount implements Account {
    private double balance;

    SavingsAccount(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient Balance!");
        }
    }

    public void checkBalance() {
        System.out.println("Balance: " + balance);
    }
}

class CurrentAccount implements Account {

    private double balance;

    CurrentAccount(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    public void withdraw(double amount) {
        balance -= amount; // Overdraft allowed
        System.out.println("Withdrawn: " + amount);
    }

    public void checkBalance() {
        System.out.println("Balance: " + balance);
    }
}
public class program1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Choose Account Type:");
        System.out.println("1. Savings");
        System.out.println("2. Current");
        int choice = sc.nextInt();

        Account acc;   

        if (choice == 1) {
            acc = new SavingsAccount(0);
        } else {
            acc = new CurrentAccount(0);
        }

        while (true) {
            System.out.println("\n1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            int option = sc.nextInt();

            switch (option) {
                case 1:
                    System.out.print("Enter Amount: ");
                    acc.deposit(sc.nextDouble());
                    break;
                case 2:
                    System.out.print("Enter Amount: ");
                    acc.withdraw(sc.nextDouble());
                    break;
                case 3:
                    acc.checkBalance();
                    break;
                case 4:
                    System.out.println("Thank You!");
                    return;
                default:
                    System.out.println("Invalid Option!");
            }
        }
    }
}
