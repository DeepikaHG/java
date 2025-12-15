class x{
    public void demo1()
    {
        System.out.println("Grand Parent");
    }
}
class y extends x{
    public void demo2(){
        System.out.println("Parent");
    }
}
class z extends y{
    public void demo3(){
        System.out.println("Child");
    }
}
public class multiinherit1 {
    public static void main(String[] args) {
        z obj=new z();
        obj.demo1();
        obj.demo2();
        obj.demo3();
    }
}
