class outer2
{
    static class inner2
    {
        void demo1(){
            System.out.println("Static nested class");
        }
    }
}
public class Staticclass {
    public static void main(String[] args) {
        outer2.inner2 obj=new outer2.inner2();
        obj.demo1();
    }
}
