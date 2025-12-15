import java.util.Scanner;

class arthmetic
{
    public int add(int a,int b)
    {
        return a+b;
    }
    public int sub(int a,int b)
    {
        return a-b;
    }
    public int multi(int a, int b)
    {
        return a*b;
    }
    public int div(int a, int b)
    {
        return a/b;
    }
}

public class Assignmethod {
    public static void main(String[] args) {
        arthmetic obj=new arthmetic();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Number:");
        int num=sc.nextInt();
        int a=obj.add(5,7);
        System.out.println(a);
        int s=obj.sub(5,3);
        System.out.println(s);
        int m=obj.multi(4,5);
        System.out.println(m);
        int d= obj.div(10,2);
        System.out.println(d);
    }
}
