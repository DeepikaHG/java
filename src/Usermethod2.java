import java.util.Scanner;

class Person1
{
    public void details(String name,int age)
    {
        System.out.println(name+" "+age);
    }
}
public class Usermethod2 {
    public static void main(String[] args) {
        Person1 obj=new Person1();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the person details:");
        String name=sc.nextLine();
        int age=sc.nextInt();
        obj.details(name,age);
        obj.details("raj",21);

    }
}
