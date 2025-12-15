class outer{
     class inner{
        public void innerMethod(){
            System.out.println("Inner class data");
        }
    }
    void details(){
         inner obj=new inner();
         obj.innerMethod();
    }
}
public class Innerclass {
    public static void main(String[] args) {
        outer obj1=new outer();
        obj1.details();
    }
}
