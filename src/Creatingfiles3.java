import java.nio.file.Files;
import java.nio.file.Paths;

public class Creatingfiles3 {
    public static void main(String[] args) {
        String s="three.txt";
        try{
            Files.write(Paths.get(s),"Hello java developers".getBytes());
            System.out.println("Created sucessfully");
        }
        catch (Exception e)
        {
            System.out.println(e);
        }
    }
}
