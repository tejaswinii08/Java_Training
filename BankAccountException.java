import java.util.Scanner;
public class BankAccountException {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int balance=5000;
        System.out.print("Enter withdrawal amount: ");
        int amount = sc.nextInt();
        if(amount<=0){
            throw new IllegalArgumentException("Invalid withdrawal amount!");
        }
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient balance!");
        }
        balance = balance - amount;
        System.out.println("Withdrawal successful!");
        System.out.println("Remaining balance: " + balance);
        sc.close();
    }
}