import java.util.Scanner;
class InvalidMarksException extends Exception {
    public InvalidMarksException(String message) {
        super(message);
    }
}
public class StudentMarksException {
    public static void checkMarks(int marks)
            throws InvalidMarksException {
        if (marks < 0 || marks > 100) {
            throw new InvalidMarksException(
                "Invalid marks! Marks must be between 0 and 100."
            );
        }
        if (marks >= 40) {
            System.out.println("Student has Passed.");
        } else {
            System.out.println("Student has Failed.");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter student marks: ");
        int marks = sc.nextInt();
        try {
            checkMarks(marks);
        } catch (InvalidMarksException e) {
            System.out.println(e.getMessage());
        }
        sc.close();
    }
}
