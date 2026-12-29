import java.util.ArrayList;
import java.util.Scanner;
public class EmployeeSalary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> salaries = new ArrayList<>();
        System.out.println("Enter 5 employee salaries:");
        for (int i = 0; i < 5; i++) {
            System.out.print("Enter salary " + (i + 1) + ": ");
            salaries.add(sc.nextInt());
        }
        System.out.println("\nEmployee Salaries:");
        for (int salary : salaries) {
            System.out.println(salary);
        }
        System.out.println("\nNumber of salaries: " + salaries.size());
        if (salaries.contains(25000)) {
            System.out.println("Salary 25000 exists.");
        } else {
            System.out.println("Salary 25000 does not exist.");
        }
        System.out.print("\nEnter index (0-4) to update salary: ");
        int index = sc.nextInt();
        if (index >= 0 && index < salaries.size()) {
            System.out.print("Enter new salary: ");
            int newSalary = sc.nextInt();
            salaries.set(index, newSalary);
            System.out.println("Salary updated successfully!");
        } else {
            System.out.println("Invalid index!");
        }
        System.out.println("\nUpdated Employee Salaries:");
        System.out.println(salaries);
        sc.close();
    }
}