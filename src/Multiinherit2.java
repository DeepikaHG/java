class vehicle1{
    String color;
    vehicle1(String color)
    {
        this.color=color;
    }
    public void vdetails()
    {
        System.out.println(color);
    }
}
class car extends vehicle1{
    String regno;int prize;
    car(String regno,int prize,String color){
        super(color);
        this.regno=regno;
        this.prize=prize;
    }
    public void cdetails(){
        System.out.println(color+" "+regno+" "+prize);
    }
}
class bike extends car{
    String name;
    bike(String name,String regno,int prize,String color){
        super(regno,prize,color);
        this.name=name;
    }
    public void bdetails(){
        System.out.println(name+" "+color+" "+regno+" " +prize);
    }
}
public class Multiinherit2 {
    public static void main(String[] args) {
        bike obj=new bike("ktm","KA13564",200000
                ,"black");
        obj.bdetails();
    }
}
