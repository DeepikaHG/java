import java.util.Scanner;

public class arraymatrix {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the rows and colm of 1st matrix");
        int r1= sc.nextInt();
        int c1= sc.nextInt();
        System.out.println("enter the rows and colm of 2nd matrix");
        int r2= sc.nextInt();
        int c2=sc.nextInt();

        int [][]A=new int[r1][c1];
        int [][]B=new int[r2][c2];
        int [][]C=new int[r1][c2];
        System.out.println("Enter elements of 1st matrix");
        for(int i=0;i<r1;i++){
            for (int j=0;j<c1;j++){
                A[i][j]=sc.nextInt();
            }
        }
        System.out.println("Enter elements of 2nd matrix ");
        for(int i=0;i<r2;i++){
            for(int j=0;j<c2;j++){
                B[i][j]=sc.nextInt();
            }
        }
        System.out.println("addition of 2 matrix"); //multi of 2 matrix
        for(int i=0;i<r1;i++) {
            for (int j = 0; j < c2; j++) {
                //C[i][j] = 0;
                //for (int k = 0; k < c1; k++) {
                    //C[i][j] = C[i][j] + A[i][k] * B[k][j]; //this for multi
                    C[i][j]=A[i][j]+B[i][j]; // this is not for multi
                }
            }
        //} for multi
        for(int i=0;i<r1;i++){
            for(int j=0;j<c2;j++){
                System.out.print(C[i][j]+" ");
            }
            System.out.println();
        }
    }
}
