import java.util.Scanner;

public class elseif {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Number:");
        int n=sc.nextInt();

        if(n>0){
            System.out.println(n+"number is positive");
        }
        else if(n<0)
        {
            System.out.println(n+"number is negative");
        }
        else {
            System.out.println("Number is 0");
        }
    }
}
