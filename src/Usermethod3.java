import java.util.Scanner;

class company
{
    public void employee(String ename,int esalary,String erole)
    {
        System.out.println(ename+" "+esalary+" "+erole);
    }
    public void department(String depname,int dID)
    {
        System.out.println(depname+" "+dID);
    }
}
public class Usermethod3 {
    public static void main(String[] args) {
        company obj=new company();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the employee name:");
        String name=sc.nextLine();
        System.out.println("Enter the employee role:");
        String role=sc.nextLine();
        System.out.println("Enter the employee salary");
        int salary=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Department name");
        String Dep=sc.nextLine();
        System.out.println("Enter Department ID");
        int dID=sc.nextInt();
        obj.employee(name,salary,role);
        obj.department(Dep,dID);
    }
}