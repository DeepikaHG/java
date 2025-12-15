import java.util.Scanner;

public class Airthematic {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a value");
        int a=sc.nextInt();
        System.out.println("enter b value");
        int b=sc.nextInt();
        System.out.println("addition"+a+b);
        System.out.println("sub"+(a-b));
        System.out.println("multi"+a*b);
        System.out.println("Div"+a/b);
        System.out.println("Mod"+a%b);
        System.out.println("Incre"+a++);
        System.out.println("Decre"+--a);
        System.out.println("Incre"+b++);
        System.out.println("Decre"+--b);
    }
}
