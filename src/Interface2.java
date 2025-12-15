interface I3{
    int a=3;
    static int b=34;
    final int c=12;
}
class i2 implements I3{

}

public class Interface2 {
    public static void main(String[] args) {
        i2 obj=new i2();
        System.out.println(obj.a);
        System.out.println(I3.b); //object is not required for static keyword
        System.out.println(obj.c);
    }
}
