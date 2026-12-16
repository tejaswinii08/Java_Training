
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class shufflearray {
    static int[] original;
    static int[] nums;
    static Random random = new Random();

    public static void reset() {
        nums = original.clone();
        System.out.println("Original Array: " + Arrays.toString(nums));
    }

    public static void shuffle() {
        nums = original.clone();

        for (int i = nums.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);

            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
        }

        System.out.println("Shuffled Array: " + Arrays.toString(nums));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        original = new int[n];
        nums = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            original[i] = sc.nextInt();
        }

        nums = original.clone();

        shuffle();
        reset();
        shuffle();

        sc.close();
    }
}
