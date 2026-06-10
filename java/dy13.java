class A {
    private int a=10;
    int b=20; 
    protected int c=30;
    public void display(){
        System.out.println("Value of a: "+a);
        System.out.println("Value of b: "+b);
        System.out.println("Value of c: "+c);
    }
}

class B extends A {
    void show(){
        System.out.println("Value of b from B: "+b); // Allowed: b has default access and B is in the same package
        System.out.println("Value of c from B: "+c); // Allowed: b has default access and B is in the same package
    }
}

public class dy13 {
    public static void main(String[] args) {
        A obj = new A();
        obj.display();
        System.out.println("Value of b from main: "+obj.b); // Allowed: b has default access
        System.out.println("Value of c from main: "+obj.c); // Allowed: c has protected access
        // System.out.println("Value of a from main: "+obj.a); // Error: a has private access in A
        B objB = new B();
        objB.show();
    }
//hw
// diff btwn types of access modifiers
}
