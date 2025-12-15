interface I1{
    void greet();//if u mention are not by default it is abstraction method (imp question)m
}
class i implements I1{
    public void greet(){
        System.out.println("Interface in java");
    }
}
public class Interface1 {
    public static void main(String[] args) {
        i obj=new i();
        obj.greet();

        }

    }
