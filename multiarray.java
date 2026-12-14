import java.util.Scanner;
public class multiarray{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of sections:");
        int sections=sc.nextInt();
        System.out.println("Enter the number of rows:");
        int rows=sc.nextInt();
        System.out.println("Enter the number of columns:");
        int columns=sc.nextInt();
        int[][][] arr=new int[sections][rows][columns];
        System.out.println("Enter array elements:");
        for(int i=0;i<sections;i++){
            for(int j=0;j<rows;j++){
                for(int k=0;k<columns;k++){
                    arr[i][j][k]=sc.nextInt();
                }
            }
        }
        System.out.println("The array is:");
        for(int i=0;i<sections;i++){
            for(int j=0;j<rows;j++){
                for(int k=0;k<columns;k++){
                    System.out.print(arr[i][j][k] + " ");
                }
                System.out.println();
            }
            System.out.println();
        }
        sc.close();
    }
}