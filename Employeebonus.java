import java.util.Scanner;
class Employee {
    protected String name;
    protected double salary;
    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
    double calculateSalary() {
        return salary;
    }
}
class Manager extends Employee {
    Manager(String name, double salary) {
        super(name, salary);
    }
    @Override
    double calculateSalary() {
        return salary * 1.20;
    }
}
class Intern extends Employee {
    Intern(String name, double salary) {
        super(name, salary);
    }
    @Override
    double calculateSalary() {
        return salary * 1.50;
    }
}
public class Employeebonus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of employees:");
        int n = sc.nextInt();
        sc.nextLine();
        Employee[] employees = new Employee[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Enter employee " + (i + 1) + " details:");
            System.out.println("Enter employee name:");
            String name = sc.nextLine();
            System.out.println("Enter employee type (M for Manager, I for Intern, E for Employee):");
            char choice = sc.next().charAt(0);
            System.out.println("Enter employee salary:");
            double salary = sc.nextDouble();
            sc.nextLine();
            if (choice == 'M' || choice == 'm') {
                employees[i] = new Manager(name, salary);
            } else if (choice == 'I' || choice == 'i') {
                employees[i] = new Intern(name, salary);
            } else {
                employees[i] = new Employee(name, salary);
            }
        }
        for (Employee employee : employees) {
            System.out.println(employee.name + " total salary: " + employee.calculateSalary());
        }
        sc.close();
    }
}