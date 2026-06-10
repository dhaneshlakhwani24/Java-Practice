public class day2 {
    public static void main(String[] args) {
        int marks = 95;
        if (marks>80) {
            if (marks>90) {
                System.out.println("Outstanding performance.");
            } else {
                System.out.println("Good");
            }
            // largest of 3 - nested if else
            //System.out.println("A Grade");
        } else if (marks>60) {
            System.out.println("B Grade");
        } else if (marks>=35) {
            System.out.println("C Grade");
        } else {
            System.out.println("Fail");
        }
    }
}

//         int x = 10;
//         Integer obj = x;
//         System.out.println(obj.getClass());
//         System.out.println(Integer.BYTES); // 4
//         System.out.println(Double.BYTES);  // 8
//         System.out.println(Character.BYTES); // 2
//         char a = 'A';
//         int b = a; // implicit casting
//         System.out.println(b); 
//         int c = 66;
//         char d = (char) c; // explicit casting
//         System.out.println(d);
//         String str = "123";
//         int num = Integer.parseInt(str); // string to int
//         System.out.println(num);
//         int num2 = 456;
//         String str2 = Integer.toString(num2); // int to string
//         System.out.println(str2 + 1);
//         int new1 = 5;
//         System.out.println(new1--); // pre-increment
//         System.out.println(new1); // post-increment
//         System.out.println(--new1); // pre-decrement
//         //condition ? value1 : value2; // ternary operator
//         int h = 1;
//         String result = (h > 5) ? "Greater" : "Smaller"; //ex-forms-edit-add
//         System.out.println(result);
//         //Task 1: Check Even or Odd
//         int number = 7;
//         String result2 = number % 2 == 0 ? "Even" : "Odd";
//         System.out.println(result2);
//         // if num/2==0 --> even
//         //Check Voting Eligibility ( greater then 18 but less then 60 )
//         int age = 55;
//         String eligibility = (age >= 18 && age < 60) ? "Eligible to Vote" : "Not Eligible to Vote";
//         System.out.println(eligibility);
//     }
// }
