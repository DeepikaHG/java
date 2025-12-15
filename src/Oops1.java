class Dog{
    String name="Munna";
    int age=5;
    String colour="brown";
}
class cat{
    String name="kitten";
    String colour="Black";
}


public class Oops1 {
    public static void main(String[] args) {
        Dog obj=new Dog();//we can create multiple obj for 1 class like (Dog obj1=new Dog())
        cat obj1=new cat();
        System.out.println("name is:"+obj.name+" "+ "Age is:"+obj.age+" "+"Colour is:"+obj.colour);
        System.out.println("Neme is:"+obj1.name+" "+"colour is:"+obj1.colour);

    }
}
