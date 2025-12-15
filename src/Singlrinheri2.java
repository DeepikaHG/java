class dog{
    String color;
    dog(String color)
    {
        this.color=color;
    }
    public void ddetails()
    {
        System.out.println(color);
    }
}
class babydog extends dog
{
    String name;
    babydog(String name, String color)
    {
        super(color);
        this.name = name;
    }

    public void bdetails() {
        System.out.println(name + " " + color);
    }
}
public class Singlrinheri2 {
    public static void main(String[] args) {
        babydog obj=new babydog("charliee","browniee");
        obj.bdetails();
    }
}
