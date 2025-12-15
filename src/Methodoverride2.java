class j1
{
    public void mobile1(String name,int rom,int model,String processor){
        System.out.println("name:"+name+" "+"Rom:"+rom+" "+"Model:"+model+" "+processor);
    }
}
class g1 extends j1
{
    public void mobile1(String name,int rom,int model,String processor){
        System.out.println("Mobile");
        System.out.println("name:"+name+" "+"Rom:"+rom+" "+"Model:"+model+" "+"Processor:"+processor);
    }
    public void laptop1(String name,int rom,int model,String processor){
        System.out.println("Laptop");
        System.out.println("name:"+name+" "+"Rom:"+rom+" "+"Model:"+model+" "+"Processor:"+processor);
    }
}
public class Methodoverride2 {
    public static void main(String[] args) {
        g1 obj=new g1();
        obj.mobile1("Redmi",128,11,"Oryon");
        obj.laptop1("Dell",500,16,"Snapdragon");
    }
}
