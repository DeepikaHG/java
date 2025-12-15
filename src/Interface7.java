interface bird{
    void bird(String color, int age);
}
interface peacock extends bird{
    void peacock_details(String color);
}
interface parrot extends bird{
    void parrot_details(String color);
}
class b3 implements bird{
    public void bird(String color,int age) {
        System.out.println("Bird color is:"+color+" "+"Age is:"+age);
    }
    public void peacock_details(String color){
        System.out.println("Peacock Color is:"+color);
    }
    public void parrot_details(String color){
        System.out.println("Parrot Color is:"+color);
    }
}
public class Interface7 {
    public static void main(String[] args) {
        b3 obj=new b3();
        obj.bird("white",2);
        obj.peacock_details("Blue");
        obj.parrot_details("Green");
    }
}
