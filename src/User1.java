import java.util.Scanner; //imp
public class User1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the name");
        String name=sc.nextLine();
        System.out.println("Enter the clg");
        String clg=sc.nextLine();
        System.out.println("Enter the age");
        int age=sc.nextInt();
        System.out.println("Enter the ph");
        int ph=sc.nextInt();
        System.out.println("Student name is:"+name+" "+"Age is: "+age+ph+" "+"college:"+clg);
    }
}
