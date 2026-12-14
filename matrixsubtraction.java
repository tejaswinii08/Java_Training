import java.util.Scanner;
public class matrixsubtraction{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number of rows:");
        int rows=sc.nextInt();
        System.out.println("Enter number of columns:");
        int columns=sc.nextInt();
        int[][] arr1=new int[rows][columns];
        int[][] arr2=new int[rows][columns];
        int[][] arr3=new int[rows][columns];
        System.out.println("Enter the elements of first matrix:");
        for(int i=0;i<rows;i++){
            for(int j=0;j<columns;j++){
                arr1[i][j]=sc.nextInt();
            }
        }
        System.out.println("Enter the elements of second matrix:");
        for(int i=0;i<rows;i++){
            for(int j=0;j<columns;j++){
                arr2[i][j]=sc.nextInt();
            }
        }
        for(int i=0;i<rows;i++){
            for(int j=0;j<columns;j++){
                arr3[i][j] = arr1[i][j] - arr2[i][j];
            }
        }
        System.out.println("The difference of two matrices is:");
        for(int i=0;i<rows;i++){
            for(int j=0;j<columns;j++){
                System.out.print(arr3[i][j] + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}