public class methodoverloading {
    static int add(int a, int b){
        return a+b;
    }
    static int add(int a,int b,int c){
        return a+b+c;
    }
    static double add(double a,double b){
        return a+b;
    }
    static double add(int a,double b){
        return a+b;
    }
    static double add(double b,int a){
        return b+a;
    }
    public static void main(String[] args) {
        System.out.println(add(3,5));
        System.out.println(add(10,3,5));
        System.out.println(add(4.5,7.89));
        System.out.println(add(8,4.59));
        System.out.println(add(4.5,7));
    }
}

