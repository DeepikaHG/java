abstract class demo{
    abstract void display();
    abstract void show();
    void java(){
        System.out.println("Normal method");
    }
}
class demo1 extends demo {
    void display() {
        System.out.println("Abstract class and method");
    }
    void show(){
        System.out.println("Welcome java full stack");
    }
}
public class Abstract1 {
    public static void main(String[] args) {
        demo1 obj = new demo1();
        obj.display();
        obj.show();
        obj.java();
    }
}
