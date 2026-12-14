import java.util.Scanner;

public class ArrayOperations {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] a = new int[100];
        int n, ch, pos, val;

        System.out.print("Enter array size: ");
        n = sc.nextInt();

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        while (true) {

            System.out.println("\n1. Insertion");
            System.out.println("2. Deletion");
            System.out.println("3. Update");
            System.out.println("4. Add");
            System.out.println("5. Display");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            ch = sc.nextInt();

            if (ch == 1) {
                System.out.print("Enter position: ");
                pos = sc.nextInt();

                System.out.print("Enter value: ");
                val = sc.nextInt();

                if (pos >= 1 && pos <= n + 1 && n < 100) {
                    for (int i = n; i >= pos; i--) {
                        a[i] = a[i - 1];
                    }
                    a[pos - 1] = val;
                    n++;
                    System.out.println("Inserted successfully");
                } else {
                    System.out.println("Invalid position");
                }
            }

            else if (ch == 2) {
                System.out.print("Enter position: ");
                pos = sc.nextInt();

                if (pos >= 1 && pos <= n) {
                    for (int i = pos - 1; i < n - 1; i++) {
                        a[i] = a[i + 1];
                    }
                    n--;
                    System.out.println("Deleted successfully");
                } else {
                    System.out.println("Invalid position");
                }
            }

            else if (ch == 3) {
                System.out.print("Enter position: ");
                pos = sc.nextInt();

                if (pos >= 1 && pos <= n) {
                    System.out.print("Enter new value: ");
                    val = sc.nextInt();

                    a[pos - 1] = val;
                    System.out.println("Updated successfully");
                } else {
                    System.out.println("Invalid position");
                }
            }

            else if (ch == 4) {
                if (n < 100) {
                    System.out.print("Enter value: ");
                    val = sc.nextInt();

                    a[n] = val;
                    n++;
                    System.out.println("Added successfully");
                } else {
                    System.out.println("Array is full");
                }
            }

            else if (ch == 5) {
                System.out.println("Array elements:");
                for (int i = 0; i < n; i++) {
                    System.out.print(a[i] + " ");
                }
                System.out.println();
            }

            else if (ch == 6) {
                System.out.println("Exit");
                break;
            }

            else {
                System.out.println("Invalid choice");
            }
        }

        sc.close();
    }
}