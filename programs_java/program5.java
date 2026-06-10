public class program5 {
    static void method1() {
        int a = 10 / 0;   
    }
    static void method2() {
        try {
            method1();
        } 
        catch (ArithmeticException e) {
            System.out.println("Handled in method2, rethrowing...");
            throw e;  
        }
    }
    public static void main(String[] args) {

        try {
            method2();
        } catch (ArithmeticException e) {
            System.out.println("Handled in main()");
        }
    }
}