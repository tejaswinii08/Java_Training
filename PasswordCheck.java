import java.util.Scanner;
public class PasswordCheck {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter Password: ");
            String password = sc.nextLine();
            if (password.length() < 8) {
                throw new IllegalArgumentException("Password must contain at least 8 character"
                );
            } else {
                System.out.println("Password accepted");
            }
        }
    }
}