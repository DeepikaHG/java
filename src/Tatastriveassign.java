class Tatastrive{
    String Course_name1;
    String Batch_name1;
    String Duration1;
    Tatastrive(String cou_name,String B_name,String duration)
    {
        Course_name1=cou_name;
        Batch_name1=B_name;
        Duration1=duration;
    }
    public void TS_details(String address,long phone){
        System.out.println("Course-"+Course_name1+" "+"Batch-"+Batch_name1+" "+Duration1);
        System.out.println(address+","+phone);
    }
}
public class Tatastriveassign {
    public static void main(String[] args) {
        Tatastrive obj=new Tatastrive("Java","JFSJD001","16weeks");
        obj.TS_details("Banglore",9865745320l);
    }
}
