class outer4
{
    void demo4()
    {
        class inner4
        {
            void demo5()
            {
                System.out.println("method local inner class");
            }
        }
        inner4 obj2=new inner4();
        obj2.demo5();
    }
}
public class Methodlocalnnerclass {
    public static void main(String[] args) {
        outer4 obj=new outer4();
        obj.demo4();
    }
}
