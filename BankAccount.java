public class BankAccount {
    private double balance;
    public void deposit(double amount){
        if(amount>0){
            balance=balance+amount;
            System.out.println("Amount Deposited: "+amount);
        }else{
            System.out.println("Invalid amount");
        }
    }
    public void withdraw(double amount){
        if(amount>0 && amount<=balance){
            balance=balance-amount;
            System.out.println("Amount withdrawn: "+amount);
        }else{
            System.out.println("Insufficient balance!");
        }
    }
    public void displaybalance(){
        System.out.println("Balance amount: "+balance);
    }
    public static void main(String[] args) {
        BankAccount b1=new BankAccount();
        b1.deposit(10000);
        b1.withdraw(4500);
        b1.displaybalance();
    }
}
