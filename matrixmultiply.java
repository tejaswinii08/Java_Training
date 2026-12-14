import java.util.Scanner;
public class matrixmultiply {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows of the first matrix:");
        int r1=sc.nextInt();
        System.out.println("Enter the number of columns of the first matrix:");
        int c1=sc.nextInt();
        System.out.println("Enter the number of rows of the second matrix:");
        int r2=sc.nextInt();
        System.out.println("Enter the number of columns of the second matrix:");
        int c2=sc.nextInt();
        if(c1!=r2){
            System.out.println("Matrix multiplication is not possible!");
        } else {
            int[][] arr1=new int[r1][c1];
            int[][] arr2=new int[r2][c2];
            int[][] arr3=new int[r1][c2];
            System.out.println("Enter the elements of the first matrix:");
            for(int i=0;i<r1;i++){
                for(int j=0;j<c1;j++){
                    arr1[i][j]=sc.nextInt();
                }
            }
            System.out.println("Enter the elements of the second matrix:");
            for(int i=0;i<r2;i++){
                for(int j=0;j<c2;j++){
                    arr2[i][j]=sc.nextInt();
                }
            }
            for(int i=0;i<r1;i++){
                for(int j=0;j<c2;j++){
                    arr3[i][j]=0;
                    for(int k=0;k<c1;k++){
                        arr3[i][j] +=arr1[i][k]*arr2[k][j];
                    }
                }
            }
            System.out.println("The multiplied matrix is:");
            for(int i=0;i<r1;i++){
                for(int j=0;j<c2;j++){
                    System.out.print(arr3[i][j]+" ");
                }
                System.out.println();
            }
        }
        sc.close();
    }
}
