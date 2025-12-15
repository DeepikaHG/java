import java.io.FileInputStream;

public class Readingfile2 {
    public static void main(String[] args) {
        try(FileInputStream obj=new FileInputStream("seven.txt")) {
            int c;
            while ((c = obj.read()) != -1) {
                System.out.println((char) c);
            }
        }
            catch(Exception e)
            {
                System.out.println(e);
            }

    }
}
