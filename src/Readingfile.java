import java.io.FileReader;

public class Readingfile {
    public static void main(String[] args) {
        try (FileReader obj = new FileReader("seven.txt"))
        {
            int c;
            while ((c=obj.read())!=-1)
            {
                System.out.print((char)c);
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}