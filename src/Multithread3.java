class Java1 implements Runnable
{
    public void run() {
        for(int i=0;i<5;i++){
            System.out.println("Java developers");
            try {
                Thread.sleep(10000);

            }
            catch (Exception e){
                System.out.println(e);
            }
        }
    }
}
class react1 implements Runnable
{
    public void run() {
        for(int i=0;i<5;i++){
            System.out.println("react developers");
            try {
                Thread.sleep(10000);

            }
            catch (Exception e){
                System.out.println(e);
            }
        }
    }
}
public class Multithread3 {
    public static void main(String[] args) {
        Java1 obj=new Java1();
        react1 obj2=new react1();

        Thread t1=new Thread(obj);
        Thread t2=new Thread(obj2);

        t1.start();
        t2.start();
    }
}
