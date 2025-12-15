class Java extends Thread{
    public void run()
    {
        for (int i = 0; i < 5; i++)
        {
            System.out.println("Java developers");
            try {
                Thread.sleep(10000); //used for time delay

            }
            catch (Exception e){
                System.out.println(e);
            }
        }
    }
}
class react extends Thread
{
    public void run()
    {
        for(int i=0;i<5;i++)
        {
            System.out.println("React developers");
            try {
                Thread.sleep(2000); //used for time delay

            }
            catch (Exception e){
                System.out.println(e);
            }
        }
    }
}

public class Multithread2 {
    public static void main(String[] args) {
        Java obj=new Java();
        react obj2=new react();
        obj.start();
        obj2.start();
    }
}
