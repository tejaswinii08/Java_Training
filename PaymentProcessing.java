
import java.util.Scanner;

class Payment {
    double amount;

    Payment(double amount) {
        this.amount = amount;
    }

    void processPayment() {
        System.out.println("Processing Payment");
    }
}

class UPIPayment extends Payment {

    UPIPayment(double amount) {
        super(amount);
    }

    @Override
    void processPayment() {
        System.out.println("\nUPI Payment");
        System.out.println("Amount: " + amount);
        System.out.println("Payment completed using UPI");
    }
}

class CreditCardPayment extends Payment {

    CreditCardPayment(double amount) {
        super(amount);
    }

    @Override
    void processPayment() {
        System.out.println("\nCredit Card Payment");
        System.out.println("Amount: " + amount);
        System.out.println("Payment completed using Credit Card");
    }
}

class CashPayment extends Payment {

    CashPayment(double amount) {
        super(amount);
    }

    @Override
    void processPayment() {
        System.out.println("\nCash Payment");
        System.out.println("Amount: " + amount);
        System.out.println("Payment completed using Cash");
    }
}

public class PaymentProcessing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1. UPI Payment");
        System.out.println("2. Credit Card Payment");
        System.out.println("3. Cash Payment");
        System.out.print("Enter payment method: ");
        int choice = sc.nextInt();
        System.out.print("Enter payment amount: ");
        double amount = sc.nextDouble();
        Payment p;
        switch (choice) {
            case 1:
                p = new UPIPayment(amount);
                p.processPayment();
                break;
            case 2:
                p = new CreditCardPayment(amount);
                p.processPayment();
                break;
            case 3:
                p = new CashPayment(amount);
                p.processPayment();
                break;
            default:
                System.out.println("Invalid payment method!");
        }
        sc.close();
    }
}
