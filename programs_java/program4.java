import java.util.Scanner;
public class program4 {
    public static void main(String[] args) {
        try {
            int arr[] = {10, 20, 30};
            System.out.println(arr[2]);   
            int a = 10 / 0;               
        } 
        catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception!");
        } 
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Index Out Of Bounds!");

        }
        catch (Exception e) {
            System.out.println("General Exception!");
        }
        System.out.println("Program Continues...");
    }
}