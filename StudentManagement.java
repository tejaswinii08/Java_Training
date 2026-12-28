import java.util.Scanner;
// Parent class
class Person {
    String name;
    int age;
    // Parameterized constructor
    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    void displayDetails() {
        System.out.println("Student Name: " + name);
        System.out.println("Age: " + age);
    }
}
// Child class
class Student extends Person {
    int rollNumber;
    int mark1, mark2, mark3;
    // Parameterized constructor
    Student(String name, int age, int rollNumber,
            int mark1, int mark2, int mark3) {
        super(name, age);
        this.rollNumber = rollNumber;
        this.mark1 = mark1;
        this.mark2 = mark2;
        this.mark3 = mark3;
    }
    // Calculate total
    int calculateTotal() {
        return mark1 + mark2 + mark3;
    }
    // Calculate average
    double calculateAverage() {
        return calculateTotal() / 3.0;
    }
    // Calculate grade
    String calculateGrade() {
        double avg = calculateAverage();
        if (avg >= 90)
            return "A";
        else if (avg >= 75)
            return "B";
        else if (avg >= 50)
            return "C";
        else
            return "Fail";
    }
    // Method overriding
    @Override
    void displayDetails() {
        super.displayDetails();
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Total Marks: " + calculateTotal());
        System.out.printf("Average: %.2f%n", calculateAverage());
        System.out.println("Grade: " + calculateGrade());
    }
}
// Main class
public class StudentManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        System.out.print("Enter Roll Number: ");
        int rollNumber = sc.nextInt();
        System.out.print("Enter Mark 1: ");
        int mark1 = sc.nextInt();
        System.out.print("Enter Mark 2: ");
        int mark2 = sc.nextInt();
        System.out.print("Enter Mark 3: ");
        int mark3 = sc.nextInt();
        Student s = new Student(name, age, rollNumber,
                                mark1, mark2, mark3);
        System.out.println("\n--- Student Details ---");
        s.displayDetails();
        sc.close();
    }
}
