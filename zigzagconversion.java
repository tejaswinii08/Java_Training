
import java.util.Scanner;

public class zigzagconversion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String s = sc.nextLine();

        System.out.print("Enter number of rows: ");
        int numRows = sc.nextInt();

        if (numRows == 1 || numRows >= s.length()) {
            System.out.println("Converted string: " + s);
            return;
        }

        StringBuilder[] rows = new StringBuilder[numRows];

        for (int i = 0; i < numRows; i++) {
            rows[i] = new StringBuilder();
        }

        int currentRow = 0;
        boolean down = true;

        for (int i = 0; i < s.length(); i++) {
            rows[currentRow].append(s.charAt(i));

            if (currentRow == 0) {
                down = true;
            } else if (currentRow == numRows - 1) {
                down = false;
            }

            if (down) {
                currentRow++;
            } else {
                currentRow--;
            }
        }

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < numRows; i++) {
            result.append(rows[i]);
        }

        System.out.println("Converted string: " + result);

        sc.close();
    }
}
