class Employee1 {
    int empId;
    String empName;
    double salary;
    Employee1(int id, String name, double sal) {
        empId = id;
        empName = name;
        salary = sal;
    }
    void display() {
        System.out.println("Employee ID: "+empId);
        System.out.println("Employee Name: "+empName);
        System.out.println("Employee Salary: "+salary);
    }
    public static void main(String[] args) {
        Employee1 emp1 = new Employee1(101, "Rahul", 25000);
        Employee1 emp2 = new Employee1(102, "Priya", 30000);
        emp1.display();
        System.out.println();
        emp2.display();
    }
}