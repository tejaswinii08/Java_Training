public class numberchange {
    static void change(int x){
        x=20;
        System.out.println("Inside method: "+x);
    }
    public static void main(String[] args){
        int a=10;
        System.out.println("Before method: "+a);
        change(a);
        System.out.println("After method: "+a);
    }
}
