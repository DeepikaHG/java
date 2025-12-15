interface ii1{
    int i= 20;
    static int a=10;
    final int b=20;
    default int d(int a,int b){
        return(a+b);
    }
    static void d1(){
        System.out.println("interface Static");
    }
}
class ii10 implements ii1{

}
public class pratise1 {
    public static void main(String[] args) {
       ii10 obj=new ii10();
       System.out.println(obj.i);
       System.out.println(ii1.a);
       System.out.println(obj.b);
       System.out.println(obj.d(4,6));
       ii1.d1();
    }
}