class payment{
    void pay(String mode, double amount){
        System.out.println("Paying "+amount+" via "+mode);
    }
}
class Upipayment extends payment{
    @Override
    void pay(String mode, double amount){
        System.out.println("Zero-fee UPI "+amount+" "+mode);
    }
}
public class dynamicdispatch{
    public static void main(String[] args){
        payment p=new Upipayment();
        p.pay("Gpay",1500);
    }
}