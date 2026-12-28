abstract class Employee {
    String name;
    int empId;

    Employee(String name, int empId) {
        this.name = name;
        this.empId = empId;
    }

    void work() {
        System.out.println(name + " is working.");
    }

    abstract void experience();
}

class Junior extends Employee {

    Junior(String name, int empId) {
        super(name, empId);
    }

    @Override
    void experience() {
        System.out.println("Experience: 1 year");
    }
}

class Senior extends Employee {

    Senior(String name, int empId) {
        super(name, empId);
    }

    @Override
    void experience() {
        System.out.println("Experience: 10 years");
    }
}

class Manager extends Employee {

    Manager(String name, int empId) {
        super(name, empId);
    }

    @Override
    void experience() {
        System.out.println("Experience: 15 years");
    }
}

public class employeemanager {
    public static void main(String[] args) {

        Junior j = new Junior("Arun", 101);
        Senior s = new Senior("Kumar", 102);
        Manager m = new Manager("Ravi", 103);

        System.out.println("Junior Employee");
        System.out.println("Name: " + j.name);
        System.out.println("ID: " + j.empId);
        j.work();
        j.experience();

        System.out.println("\nSenior Employee");
        System.out.println("Name: " + s.name);
        System.out.println("ID: " + s.empId);
        s.work();
        s.experience();

        System.out.println("\nManager Employee");
        System.out.println("Name: " + m.name);
        System.out.println("ID: " + m.empId);
        m.work();
        m.experience();
    }
}