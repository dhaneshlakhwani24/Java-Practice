// 1) Bank Locker System
//Create a Locker class where:
//lockerCode is private
//Create methods:
//    setCode()
//    openLocker(int enteredCode)
//Locker opens only if code matches.

class Locker {
    private int lockerCode;

    public void setCode(int code) {
        lockerCode = code;
    }

    public void openLocker(int enteredCode) {
        if (enteredCode == lockerCode) {
            System.out.println("Locker opened!");
        } else {
            System.out.println("Incorrect code. Locker remains closed.");
        }
    }
}

// 2) Employee Salary Control
//Create an Employee class where:
//salary is private
//Create methods to:
//   set salary (salary must be greater than 0)
//   get salary
//Salary should not be modified directly.

class Employee {
    private double salary;

    public void setSalary(double newSalary) {
        if (newSalary > 0) {
            salary = newSalary;
        } else {
            System.out.println("Salary must be greater than 0.");
        }
    }

    public double getSalary() {
        return salary;
    }
}

// 3) Create a User class where:
//password is private
//Create methods to:
//   setPassword()
//   login(String enteredPassword)
//Password should not be printed or accessed directly.

class User {
    private String password;

    public void setPassword(String newPassword) {
        password = newPassword;
    }

    public void login(String enteredPassword) {
        if (enteredPassword.equals(password)) {
            System.out.println("Login successful!");
        } else {
            System.out.println("Incorrect password. Login failed.");
        }
    }
}

public class day8 {
    
    public static void main(String[] args) {
        Locker myLocker = new Locker();
        myLocker.setCode(1234);
        myLocker.openLocker(1234);
        myLocker.openLocker(4321); 
        
        Employee emp = new Employee();
        emp.setSalary(50000);
        System.out.println("Employee Salary: " + emp.getSalary());

        User user = new User();
        user.setPassword("mySecret");
        user.login("mySecret");
        user.login("wrongPassword");
    }
}
