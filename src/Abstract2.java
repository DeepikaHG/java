abstract class d{
    abstract void person(String name,int age);
}
class ab extends d{
    void person(String name, int age) {
        System.out.println(name+" "+age);
    }
}
public class Abstract2 {
    public static void main(String[] args) {
        ab obj=new ab();
        obj.person("Deepika",22);
    }
}
