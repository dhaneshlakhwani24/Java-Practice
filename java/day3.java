import java.util.Scanner;

public class day3 {
    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        // System.out.print("Enter age: ");
        // int age = sc.nextInt();
        // System.out.println("Age is: " + age);
        // switch case
        // Scanner sc = new Scanner(System.in);
        // System.out.print("Enter a number : ");
        // int num = sc.nextInt();
        // int i = 10;
        // do {
        // System.out.println("Hello");
        // }       
        // while (i < 5);
        // 1-100 --> /3 - fizz /5 - buzz /3&5 - fizzbuzz 98-break
        // int i=1;
        // while(i<=100)
        // {
        //     if(i%3==0 && i%5==0)
        //     {
        //         System.out.println("FizzBuzz");
        //     }
        //     else if(i%3==0)
        //     {
        //         System.out.println("Fizz");
        //     }
        //     else if(i%5==0)
        //     {
        //         System.out.println("Buzz");
        //     }
        //     else
        //     {
        //         System.out.println(i);
        //     }
        //     if(i==98)
        //     {
        //         break;
        //     }
        //     i++;
        // }
        // int num = 2;
        
        // while(num<=10)
        // {
        //     if(num%2==0)
        //     {
        //         System.out.println(num);
        //     }
        //     num++;
        // }
        // for (int i = 1; i <= 10; i++) {
        //     System.out.println(num + " x " + i + " = " + (num * i));
        // }
        // System.out.print("Enter any character: ");
        // char ch = sc.next().charAt(0);
        // switch (ch) {
        //     case 'a':
        //         System.out.println("Vowel");
        //         break;
        //     case 'e':
        //         System.out.println("Vowel");
        //         break;
        //     case 'i':
        //         System.out.println("Vowel");
        //         break;
        //     case 'o':
        //         System.out.println("Vowel");
        //         break;
        //     case 'u':
        //         System.out.println("Vowel");
        //         break;
        //     default:
        //         System.out.println("Consonant");
        //Write a program to check whether a number is prime.

        // Scanner sc = new Scanner(System.in);
        // System.out.print("Enter a number: ");
        // int num = sc.nextInt();
        // num % (1 - (num-1)) == 0
        // for(int i =2; i<num; i++)
        // {
        //     if(num%i==0)
        //     {
        //         System.out.println("Not a prime number");
        //         break;
        //     }
        //     else
        //     {
        //         System.out.println("Prime number");
        //         break;
        //     }
        //Count the number of even and odd digits between 19 to  87 ( count including 19 & 87 )
        // countingeven if num%2==0 --> countingeven++ else countingodd++
        // int countingeven = 0;
        // int countingodd = 0;
        // for (int num = 19; num <= 87; num++) {
        //     if (num % 2 == 0) {
        //         countingeven++;
        //     } else {
        //         countingodd++;
        //     }
        // }
        // System.out.println("Even digits count: " + countingeven);
        // System.out.println("Odd digits count: " + countingodd);
        //user input n --> columns ; rows --> column number *
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of columns: ");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
                
            }
            System.out.println();
        }

        
    }
}
