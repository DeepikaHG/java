abstract class E{
    String color;
    String name;
    E(String name,String color){
        this.name=name;this.color=color;
    }
    abstract void bird1();
    abstract void bird2 (String name, String color, int age);
    void dog(String name,String breed,String color){
        System.out.println(name+" "+breed+" "+color);
    }
}
class F extends E{
    F(String name,String color){
        super(name, color);
    }
    void bird1(){
        System.out.println(name+" "+color);
    }
    void bird2(String name,String color,int age){
        System.out.println(name+" "+color+" "+age);
    }
}

public class Abstract4 {
    public static void main(String[] args) {
       F obj=new F("peacock","blue");
       obj.bird1();
       obj.bird2("pigeon","gray",5);
       obj.dog("charliee"," german","white");
    }
}
