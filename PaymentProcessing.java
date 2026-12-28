class Payment {
    double amount;
    // Constructor
    Payment(double amount) {
        this.amount = amount;
    }
    void processPayment() {
        System.out.println("Processing payment");
    }
}
class UPIPayment extends Payment {
    UPIPayment(double amount) {
        super(amount);
    }
    @Override
    void processPayment() {
        System.out.println("UPI Payment");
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
        System.out.println("Credit Card Payment");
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
        System.out.println("Cash Payment");
        System.out.println("Amount: " + amount);
        System.out.println("Payment completed using Cash");
    }
}
public class PaymentProcessing {
    public static void main(String[] args) {
        // Parent class references
        Payment p1 = new UPIPayment(1500.0);
        Payment p2 = new CreditCardPayment(2500.0);
        Payment p3 = new CashPayment(500.0); 
        // Runtime polymorphism
        p1.processPayment();
        p2.processPayment();
        p3.processPayment();
    }
}
