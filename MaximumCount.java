import java.util.Scanner;

public class MaximumCount {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] nums = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        int pos = 0, neg = 0;

        for (int i = 0; i < n; i++) {
            if (nums[i] > 0) {
                pos++;
            } else if (nums[i] < 0) {
                neg++;
            }
        }

        System.out.println("Maximum count: " + Math.max(pos, neg));

        sc.close();
    }
}