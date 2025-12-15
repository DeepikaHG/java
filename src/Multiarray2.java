import java.util.Scanner;

public class Multiarray2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of rows and columns");
        int r=sc.nextInt();
        int c=sc.nextInt();
        int [][] array=new int[r][c];
        System.out.println("Enter the array elements");

        for (int i = 0; i < r; i++) //rows
        {
            for (int j = 0; j < c; j++) //columns
            {
                array[i][j]= sc.nextInt();
            }
            System.out.println();
        }
        for (int i=0;i<r;i++)
        {
            for (int j=0;j<c;j++)
            {
                System.out.print(array[i][j]);
            }
            System.out.println();
        }
    }
}


