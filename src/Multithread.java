class multi extends Thread //thread is inbuilt
{
    public void run() // by default method name is run if we give are not
    {
        System.out.println("Thread 1");
    }
}
class multi2 extends Thread
{
    public void run()
    {
        System.out.println("Thread 2");
    }
}
public class Multithread {
    public static void main(String[] args) {
        Thread t1=new multi();
        t1.start();// if we call run it is normal but here thread so start is used
        Thread t2=new multi2();
        t2.start();
    }
}
