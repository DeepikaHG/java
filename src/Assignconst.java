class person
{
    String name1; int age1;
    person(String name,int age)
    {
        name1=name;
        age1=age;
    }
    public void details()
    {
        System.out.println(name1+" "+age1);
    }
}

public class Assignconst {
    public static void main(String[] args) {
       person obj=new person("Deepika", 22);
       obj.details();
    }
}
