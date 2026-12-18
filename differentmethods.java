public class differentmethods {
    static int multiply(int a, int b){
        return a*b;
    }
    static int add(int a,int b,int c){
        return a+b+c;
    }
    static double divide(double a,double b){
        return a/b;
    }
    public static void main(String[] args) {
        System.out.println(multiply(3,5));
        System.out.println(add(10,3,5));
        System.out.println(divide(4.5,7.89));
    }
}
