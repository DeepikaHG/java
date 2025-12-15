interface I10{ //Prent1  //multiple inhertiance
    void add(int a,int b);
}
interface I7{ // parent2
    void sub(int a,int b);
}
class  A20 implements I10,I7{ //child
    public void add(int a,int b){
        System.out.println(a+b);
    }
    public void sub(int a, int b) {
        System.out.println(a-b);
    }
}
public class Interface4 {
    public static void main(String[] args) {
        A20 obj=new A20();
        obj.add(5,5);
        obj.sub(9,5);
    }
}

