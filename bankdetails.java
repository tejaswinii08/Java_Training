public class bankdetails {
    String name;
    long account_number;
    double balance;
    void displaydetails(){
        System.out.println("Account holder's name: "+name);
        System.out.println("Account number: "+account_number);
        System.out.println("Account balance: "+balance);
    }
    public static void main(String[] args){
        bankdetails b1=new bankdetails();
        b1.name="Arun";
        b1.account_number = 115479739;
        b1.balance=250006.89;
        b1.displaydetails();
        System.out.println();
        bankdetails b2=new bankdetails();
        b1.name="Anu";
        b1.account_number = 1167459874;
        b1.balance=400086.00;
        b1.displaydetails();

    }
}
