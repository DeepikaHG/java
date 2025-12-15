class Car{
    String name="Swift";
    int prize=1000000;
    String colour="Red";
    int model=2024;
    String reg_no="KA135264";
}
class Bike{
    String name="pulsar";

    int prize=150000;
    String colour="Black";
}


public class Oops3 {
    public static void main(String[] args) {
        Car obj=new Car();
        Bike obj1=new Bike();
        System.out.println(obj.name+" "+"prize-"+obj.prize+" "+obj.colour+" "+"model-"+obj.model+" "+"reg_no-"+obj.reg_no);
        System.out.println(obj1.name+" "+"prize-"+obj1.prize+" "+obj1.colour);

    }
}
