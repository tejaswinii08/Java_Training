
import java.util.Scanner;
public class maximumwords {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of sentences: ");
        int n = sc.nextInt();
        sc.nextLine();
        String[] sentences = new String[n];
        int max = 0;
        for (int i = 0; i < n; i++) {
            System.out.print("Enter sentence: ");
            sentences[i] = sc.nextLine();
            int count = sentences[i].split(" ").length;
            if (count > max) {
                max = count;
            }
        }
        System.out.println("Maximum number of words: " + max);
        sc.close();
    }
}
