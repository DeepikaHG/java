import java.util.Scanner;

public class Array5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array elements:");
        int size = sc.nextInt();  //5
        int[] array = new int[size];
        System.out.println("Enter the array elements:");
        for (int i = 0; i < size; i++) {
            array[i] = sc.nextInt();
        }
        int sum = 0;
        for (int i = 0; i < size; i++) {
            sum += array[i]; //sum=sum+array[i]
        }
        System.out.println("sum is:" + sum);
        int avg=sum/size; //if want average
        System.out.println("Avg is:"+avg);
    }
}

