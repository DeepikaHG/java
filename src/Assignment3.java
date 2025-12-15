class cat1{
    String name;
    String color;
    cat1(String name,String color){
        this.name=name;
        this.color=color;
    }
    public void cdetails(){
        System.out.println(name+" "+color);
    }
}
class bcat extends cat1{
    int age;
    bcat(String name,String color,int age){
        super(name,color);
        this.age=age;
    }
    public void cdetails(){
        System.out.println(name+" "+age+"years"+" "+"color is"+" "+color);
    }
}
public class Assignment3 {
    public static void main(String[] args) {
        bcat obj=new bcat("Kitten","White",5);
        obj.cdetails();
    }
}
