import java.io.File;
import java.io.FileWriter;

public class Writingfile {
    public static void main(String[] args) {
        File obj=new File("five.txt");
        try{
            if(obj.createNewFile()){
                System.out.println("File created successfully");
            }
            else {
                System.out.println("Failed to create a file");
            }
            FileWriter obj1=new FileWriter("five.txt");
            obj1.write("Banglore is coolest city");
            obj1.close();
            
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }
}
