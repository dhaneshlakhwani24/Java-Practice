// class Parent {
//     Parent() {
//         System.out.println("Parent class constructor called");
//     }
    
// }
// class Child extends Parent {
//     Child() {
//         super();
//         System.out.println("Child class constructor called");
//     }
// }

// public class day12 {
//     public static void main(String[] args) {
//         Child c1 = new Child();
//     }
// }
// public class day12{
//     public static void main(String[] args) {
//         Animal a = new Dog();
//         a.Eat();
//     }
// }

// abstract class Animal {
//     abstract void Eat(); // declaring 
// }

// class Dog extends Animal{
//     void Eat(){
// 		System.out.println("Eats Chapati");
// 	}
// }

class day12 {
        public static void main(String[] args) {
        System.out.println("Start");
        try{ // risky code
            int a = 10;
            int b = 2;
            System.out.println(a/b);
        }
        catch(Exception e){ // handling exception
            System.out.println("Cannot divide by 0");
        }
        finally{ // it excutes always whether we get exception or not
            System.out.println("Exit");
        }

    }

}