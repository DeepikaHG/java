class vehicle{
    String name1;
    String Regno1;
    int prize1;
    vehicle(String name,String Regno,int prize)
    {
        name1=name;Regno1=Regno;prize1=prize;
    }
    public void vdetails(String colour){
        System.out.println("Vehicle name-"+name1+","+Regno1+","+prize1+","+"colour-"+colour);
    }
}
public class Vehicleassign{
    public static void main(String[] args) {
        vehicle obj = new vehicle("Benz", "KA135654", 8000000);
        obj.vdetails("white");
    }
}
