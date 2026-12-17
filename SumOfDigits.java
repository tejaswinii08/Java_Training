
import java.util.Scanner;

public class SumOfDigits {

    static int sum(int n) {
        int sum = 0;

        while (n > 0) {
            int digit = n % 10;
            sum = sum + digit;
            n = n / 10;
        }

        return sum;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int result = sum(n);

        System.out.println("Sum of digits = " + result);

        sc.close();
    }
}
