public class heirarchicalbirds {
    void fly(){
        System.out.println("All birds fly.");
    }
    public static void main(String[] args){
        Eagle e =new Eagle();
        Penguin p=new Penguin();
        e.fly();
        e.high();
        p.fly();
        p.cannotfly();

    }
}
class Eagle extends heirarchicalbirds{
    void high(){
        System.out.println("Eagle flies very high.");
    }
}
class Penguin extends heirarchicalbirds{
   void cannotfly(){
    System.out.println("Penguin is a bird which cannot fly.");
   }
}
