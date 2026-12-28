import java.util.Scanner;
public class ProductQuantity {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter product quantity: ");
            int quantity = sc.nextInt();
            if (quantity <= 0) {
                throw new IllegalArgumentException(
                    "Quantity must be greater than zero"
                );
            } else {
                int totalPrice = quantity * 100;
                System.out.println("Total Price: Rs. " + totalPrice);
            }
        }
    }
}
