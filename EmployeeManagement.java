import java.util.Scanner;
// Parent class
class Employee {
    String name;
    int employeeId;
    double salary;
    // Constructor
    Employee(String name, int employeeId, double salary) {
        this.name = name;
        this.employeeId = employeeId;
        this.salary = salary;
    }
}
// Child class
class Manager extends Employee {
    double bonus;
    // Constructor
    Manager(String name, int employeeId, double salary, double bonus) {
        super(name, employeeId, salary);
        this.bonus = bonus;
    }
    // Calculate total salary
    double calculateTotalSalary() {
        return salary + bonus;
    }
    // Display details
    void displayDetails() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Basic Salary: " + (int)salary);
        System.out.println("Bonus: " + (int)bonus);
        System.out.println("Total Salary: " + (int)calculateTotalSalary());
    }
}
// Main class
public class EmployeeManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        int employeeId = sc.nextInt();
        double salary = sc.nextDouble();
        double bonus = sc.nextDouble();
        Manager m = new Manager(name, employeeId, salary, bonus);
        m.displayDetails();
        sc.close();
    }
}
