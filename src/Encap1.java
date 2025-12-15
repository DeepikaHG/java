class enc {
    private String name = "ajay";
    private int age = 18;

    public void setName(String name1) { //modify the string name
        name=name1;
    }

    public void setAge(int age1) { //modify the int age
        age=age1;
    }

    public String getName(){
        return name;
    }
    public int getAge() {
        return age;
    }
}
public class Encap1 {
    public static void main(String[] args) {
        enc obj=new enc();
        obj.setName("Abhi");
        obj.setAge(5);
        System.out.println(obj.getName()+" "+obj.getAge());
    }
}
