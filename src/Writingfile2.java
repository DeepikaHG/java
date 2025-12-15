import java.io.FileOutputStream;
import java.io.StringReader;

public class Writingfile2 {
    public static void main(String[] args) {
        String content="img1.jpg";
        try(FileOutputStream obj=new FileOutputStream("six.jpg"))
        {
            byte[] bytes=content.getBytes();
            obj.write(bytes);
            System.out.println("created succesfully");
        } catch (Exception e) {
            System.out.println(e);
        }

    }
}
