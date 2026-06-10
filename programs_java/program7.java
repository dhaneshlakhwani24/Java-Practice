public class program7 {
    public static void main(String[] args) {
    try {
            try {
                int a = 10 / 0;   // Arithmetic Exception
            } 
            catch (ArithmeticException e) {
                System.out.println("Inner Catch -- Arithmetic Exception");
            }
            int arr[] = {1, 2, 3};
            System.out.println(arr[5]);   // Array Exception
        } 
        catch (ArrayIndexOutOfBoundsException e) 
        {
            System.out.println("Outer Catch -- Array Index Exception");
        }
    }
}
    
