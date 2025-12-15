interface IH1{
    void greet();
}
interface IH2 extends IH1{
    void greet1();
}
interface IH3 extends IH1{
    void greet2();
}
class demo4 implements IH1{
    public void greet() {

        System.out.println("Hello");
    }
    public void greet1(){

        System.out.println("how");
    }
    public void greet2(){

        System.out.println("are you");
    }
}
public class Interface6 {
    public static void main(String[] args) {
        demo4 obj=new demo4();
        obj.greet();
        obj.greet1();
        obj.greet2();
    }
}
