import java.io.File;

public class Creatingfile { //used for txt file
    public static void main(String[] args) {
        File obj=new File("one.txt");
        try{
            if(obj.createNewFile()){
                System.out.println("File created successfully");
            }
            else
            {
                System.out.println("Failed to create the file");
            }
        } catch (Exception e) {
            System.out.println(e); // e gives what type of exception

        }
    }
}
