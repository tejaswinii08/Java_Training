import java.util.Scanner;
public class evenoroddstatic {
    static void check(int x){
        if(x%2==0){
            System.out.println("The number is even.");
        }else{
            System.out.println("The number is odd.");
        }
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number to check: ");
        int x=sc.nextInt();
        check(x);
    }
}
