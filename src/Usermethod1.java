class java
{
    public void greet()
    {
        System.out.println("Hello Developer");
    }
    public int add(int a,int b)
    {
        return a+b;
    }
    public int sub(int a,int b)
    {
        return a-b;
    }
}
public class Usermethod1 {
    public static void main(String[] args) {
        java obj=new java();
        obj.greet();  //method call
        int r=obj.add(4,1);
        System.out.println(r);
        int s=obj.sub(5,3);
        System.out.println(s);
    }
}
