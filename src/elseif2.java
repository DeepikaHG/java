import java.util.Scanner;

public class elseif2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a marks:");
        int m = sc.nextInt();
        if (m > 90) {
            System.out.println("It is A");
        } else if (m > 80) {
            System.out.println("It is b");
        } else if (m > 70) {
            System.out.println("It is c");
        } else if (m > 60) {
            System.out.println("It is d");
        } else if (m > 50) {
            System.out.println("It is e");
        } else {
            System.out.println("It is Fail");
        }
    }
}


