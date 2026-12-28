import java.util.Scanner;
public class DivideException{
    static void divide(int a,int b){
        if(b==0){
            throw new ArithmeticException("Cannot divide by zero");
        }
        System.out.println("Result "+(a/b));
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter first number: ");
        int num1=sc.nextInt();
        System.out.println("Enter second number: ");
        int num2=sc.nextInt();
        try {
            divide(num1,num2);
        } catch (ArithmeticException e) {
            System.out.println("Exception caught: "+e.getMessage()); 
        }
        sc.close();
    }
}