import java.util.Scanner; //important pgm Largest of 2 num also imp pgm

public class Leapyear {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Year:");
        int year=sc.nextInt();
        if((year%4==0 && year%100!=0) || (year%400==0))
        {
            System.out.println(year+"It is a Leap year");
        }
        else {
            System.out.println(year+"It is not a leap year");
        }
    }
}
