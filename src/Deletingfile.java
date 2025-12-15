import java.io.File;

public class Deletingfile {
    public static void main(String[] args) {
        File obj=new File("one.txt");
        if(obj.exists())
        {
            if(obj.delete())
            {
                System.out.println("File dleted successfully");
            }
            else {
                System.out.println("Failed to delete the file");
            }
        }
        else {
            System.out.println("Fail not exists");
        }
    }
}
