import java.util.*;
public class stack{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Integer> stack = new Stack<>();
        System.out.println("Enter five numbers:");
        for (int i = 0; i < 5; i++) {
            int num = sc.nextInt();
            stack.push(num);
        }
        System.out.println("Stack: " + stack);
        System.out.println("Enter the number to search:");
        int search = sc.nextInt();
        if (stack.contains(search)) {
            int position = stack.search(search);
            System.out.println(search + " found at position "
                    + position + " from the top.");
        } else {
            System.out.println("Number not found in the stack.");
        }
        int removed = stack.pop();
        System.out.println("Removed top number: " + removed);
        System.out.println("Stack after removing top number: " + stack);
        sc.close();
    }
}