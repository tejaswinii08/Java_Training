public class superfruit {
    String name="Mango"; 
    public static void main(String[] args){
        juice j=new juice();
        j.display();
    }
}
class juice extends superfruit{
    String name="Apple juice";
    void display(){
        System.out.println(name);
        System.out.println(super.name);
    }
}

