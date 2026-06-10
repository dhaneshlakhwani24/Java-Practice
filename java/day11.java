class Student {
    String name;
    int age;
    String grade;

    Student() {
        this("dhanesh", 21, "A");
        System.out.println("Default constructor called");
    }
    Student(String name, int age, String grade) {
        this.name = name;
        this.age = age;
        this.grade = grade;
        System.out.println("Parameterized constructor called");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Grade: " + grade);
    }
}


public class day11 {
    public static void main(String[] args) {
        Student s1 = new Student();
        // Student s2 = new Student("Alice", 20, "A");
    }
}
