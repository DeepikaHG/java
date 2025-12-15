class A
{
    A() //Constructor
    {
        System.out.println("hello");
    }
    A(int a) //Constructor
    {
        System.out.println(a);
    }
    A(int a,int b) //Constructor
    {
        System.out.println(a+" "+b);
    }
}
public class Constructor1 {
    public static void main(String[] args) {
        A obj=new A();
        A obj1=new A(3);
        A obj2=new A(3,5);
    }
}
