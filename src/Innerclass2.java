class outer1{
    private int age=18; // inner class almost private
    public class inner1{
        int getValue(){
            return age;
        }
    }
}

public class Innerclass2 {
    public static void main(String[] args) {
        outer1 obj=new outer1();
        outer1.inner1 obj2=obj.new inner1(); //when variable is private use this syntax
        System.out.println(obj2.getValue());
    }
}
