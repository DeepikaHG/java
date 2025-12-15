import java.util.Scanner;

public class Array6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements");
        int size = sc.nextInt();
        int[] array = new int[size];
        System.out.println("enter the array elements ");
        for (int i = 0; i < size; i++)
        {
            array[i] = sc.nextInt();
        }
        System.out.println("enter the element");
        int element = sc.nextInt();
        int count = 0;
        for (int i = 0; i < size; i++){
            if (array[i] == element) {
                count++;
            }
        }
            System.out.println(element + "is repeated " + count + "times");
        }
    }

