public class practice1 {
    // Create functions to:Deposit amount --> Withdraw amount --> Check balance
    // static void depositAmount(double amount) {
    //     System.out.println("Deposited: " + amount);
    // }
    // static void withdrawAmount(double amount) {
    //     System.out.println("Withdrawn: " + amount);
    // }
    // static void checkBalance(double balance) {
    //     System.out.println("Current Balance: " + balance);
    // }
    // public static void main(String[] args) {
    //     depositAmount(5000);
    //     withdrawAmount(2000);
    //     checkBalance(3000);
    // }

    //recursive function to print the Fibonacci series.
    // static int fibonacci(int n) {
    //     if (n <= 1) {
    //         return n;
    //     }
    //     return fibonacci(n - 1) + fibonacci(n - 2);
    // }
    // public static void main(String[] args) {
    //     int n = 10; 
    //     System.out.println("Fibonacci Series:");
    //     for (int i = 0; i < n; i++) {
    //         System.out.print(fibonacci(i) + " ");
    //     }
    // }

    //recursive function to find the GCD of two numbers.
    // static int gcd(int a, int b) {
    //     if (b == 0) {
    //         return a;
    //     }
    //     return gcd(b, a % b);
    // }
    // public static void main(String[] args) {
    //     int a = 56, b = 98;
    //     System.out.println("GCD of " + a + " and " + b + " is: " + gcd(a, b));
    // }

    // recursive function to reverse a string
    // static String reverseString(String str) {
    //     if (str.isEmpty()) {
    //         return str;
    //     }
    //     return str.charAt(str.length() - 1) + reverseString(str.substring(0, str.length() - 1));
    // }
    // public static void main(String[] args) {
    //     String str = "HelloWorld";
    //     String reversedStr = reverseString(str);
    //     System.out.println("Reversed string: " + reversedStr);
    // }

    //recursive function to check whether a string is a palindrome
    // static void checkPalindrome(String s, int i) {
    //     if (i == s.length() / 2) {
    //         System.out.println("Palindrome");
    //         return;
    //     }

    //     if (s.charAt(i) != s.charAt(s.length() - 1 - i)) {
    //         System.out.println("Not Palindrome");
    //         return;
    //     }

    //     checkPalindrome(s, i + 1);
    // }

    // public static void main(String[] args) {
    //     String str = "Hello";
    //     checkPalindrome(str, 0);
    // }

}