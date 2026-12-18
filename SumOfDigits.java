import java.util.Scanner;
class SumOfDigits{
    static int SumOfDigits(int n) {
        if(n==0){
            return 0;
        }else{
            return (n%10)+SumOfDigits(n/10);
        }
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num=sc.nextInt();
        System.out.print("Sum of digits is: "+SumOfDigits(num));
    }
}