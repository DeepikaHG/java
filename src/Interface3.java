interface I5{
    default int demo(int a,int b){ //interface only use default method and doesnt support void method
        return a+b;
    }
    static void demo1(){
        System.out.println("Static methods");
    }
}
class i4 implements I5{

}
public class Interface3 {
    public static void main(String[] args) {
        i4 obj=new i4();
        System.out.println(obj.demo(5,5));
        I5.demo1();
    }
}

