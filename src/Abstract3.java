abstract class D{
    String name;
    D(String name){
        this.name=name;
    }
    abstract void details();
}
class e extends D{
    e(String name){
        super(name);
    }
    void details(){
        System.out.println(name);
    }
}
public class Abstract3 {
    public static void main(String[] args) {
        e obj=new e("Deepika");
        obj.details();
    }
}
