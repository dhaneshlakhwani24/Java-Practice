import java.util.Scanner;
public class day4 {

        // static void greeting() {
        //     System.out.println("Hello, welcome to Java functions!");
        // }
        // static void sum(int a, int b) {
        //     int result = a + b;
        //     System.out.println("Sum is: " + result);
        // }
        // static int getNumber() {
        //     return 42;
        // }
        // static int sumOfNumbers(int a, int b) {
        //     return a + b;
        // }
        //max of 3numbers
        // static int maxOfThree(int a, int b, int c) {
        //     if (a >= b && a >= c) {
        //         return a;
        //     } else if (b >= a && b >= c) {
        //         return b;
        //     } else {
        //         return c;
        //     }
        // }
        //sumofall 1+2+3+4+5..10
        // static int sumAll(int n){
        //     int sum=0;
        //     for(int i=1;i<=n;i++){
        //         sum=sum+i;
        //     }
        //     return sum;
        // }
        // recursion --> base condn + recursive call
        // static int factorial(int n){
        //     if(n==0 || n==1){
        //         return 1; //base condn
        //     } 
        //     return n * factorial(n - 1); //recursive call
        // }
        // static int sumOfNumbers(int n)
        // {
        //     if (n == 0) {
        //         return 0;
        //     }
        //     return n + sumOfNumbers(n - 1);
        // } str-->length , charAt , compare , return
        static void countNumOfVowels(String str)
        {
            int count = 0;
            for (int i = 0; i < str.length(); i++) {
                char ch = str.charAt(i);
                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ||
                    ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') {
                    count++;
                }
            }
            System.out.println("Number of vowels: " + count);
        }


        
    public static void main(String[] args) {
        //functions
        // greeting();
        // sum(5, 10);
        // int number = getNumber();
        // System.out.println("The number is: " + number);
        // Scanner sc = new Scanner(System.in);
        // System.out.print("Enter first number: ");
        // int a = sc.nextInt();
        // System.out.print("Enter second number: ");
        // int b = sc.nextInt();
        // System.out.println("Sum of " + a + " and " + b + " is: " + sumOfNumbers(a, b));
        // Scanner sc = new Scanner(System.in);
        // System.out.print("Enter first number: ");
        // int a = sc.nextInt();
        // System.out.print("Enter second number: ");
        // int b = sc.nextInt();
        // System.out.print("Enter third number: ");
        // int c = sc.nextInt();
        // System.out.println("The maximum of " + a + ", " + b + ", and " + c + " is: " + maxOfThree(a, b, c));
        // int n=10;
        // System.out.println("Sum of all numbers from 1 to " + n + " is: " + sumAll(n));
        // int n = 10;
        // System.out.println(sumOfNumbers(n));
        String name="Alice";
        System.out.println("Hello " + name + ", welcome to Java programming!");
        name = "Bob"+name;
        System.out.println("Hello " + name + ", welcome to Java programming!");
        System.out.println(name.charAt(4));
        String a = "Hello";
        String b = "World";
        //comparing strings
        System.out.println(a.equals(b));
        //concatenation
        String c = a+b;
        System.out.println(c);
        //string input
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String userName = sc.nextLine();
        System.out.println("Hello " + userName + ", welcome to Java programming!");
        //reverse a string
        // System.out.print("Enter a string to reverse: ");
        // String str = sc.nextLine();
        // String reversedStr = "";
        // for (int i = str.length() - 1; i >= 0; i--) {
        //     reversedStr += str.charAt(i);
        // }
        // System.out.println("Reversed string: " + reversedStr);
        System.out.print("Enter a string to count vowels: ");
        String str = sc.nextLine();
        countNumOfVowels(str);

    }
}
