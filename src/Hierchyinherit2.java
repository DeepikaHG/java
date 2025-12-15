class car1{
    String ftype;int noseat;
    car1(String ftype,int noseat){
        this.ftype=ftype;
        this.noseat=noseat;
    }
    public void cdetails(){
        System.out.println("Type:"+ftype+"  "+"No of seat:"+noseat);
    }
}
class BNW extends car1{
    String color;int prize;int model;
    BNW(String color,int prize,int model,String ftype,int noseat){
        super(ftype,noseat);
        this.color=color;this.prize=prize;this.model=model;
    }
    public void bdetails(){
        System.out.println("BNW");
        System.out.println(color+" "+prize+" "+model);
    }
}
class swift extends car1{
    String color1;int prize1;int model1;
    swift(String color1,int prize1,int model1,String ftype,int noseat){
        super(ftype,noseat);
        this.color1=color1;this.prize1=prize1;this.model1=model1;
    }
    public void sdetails(){
        System.out.println("Type:"+ftype+"  "+"No of seat:"+noseat);
        System.out.println("Swift");
        System.out.println(color1+" "+prize1+" "+model1);
    }
}
public class Hierchyinherit2 {
    public static void main(String[] args) {
        BNW obj=new BNW("White",250000,2025,"Petrol",4);
        obj.cdetails();
        obj.bdetails();
        swift obj1=new swift("Black",1000000,2025,"CNG",5);
        obj1.sdetails();

    }
}
