
import java.util.Scanner;

public class findduplicatenum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] nums = new int[n + 1];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n + 1; i++) {
            nums[i] = sc.nextInt();
        }

        int slow = nums[0];
        int fast = nums[0];

        // Find meeting point
        do {
            slow = nums[slow];
            fast = nums[nums[fast]];
        } while (slow != fast);

        // Find duplicate number
        slow = nums[0];

        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }

        System.out.println("Duplicate number: " + slow);

        sc.close();
    }
}
