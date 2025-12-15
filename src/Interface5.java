interface IM1{
    void add(int a,int b);
}
interface i25 extends IM1{
    void sub(int c,int d);
}
class demo3 implements i25{
    public void add(int a, int b) {
        System.out.println(a + b);
    }
    public void sub(int c, int d) {

        System.out.println(c-d);
    }
}
public class Interface5 {
    public static void main(String[] args) {
        demo3 obj=new demo3();
        obj.add(4,5);
        obj.sub(9,5);
    }
}
