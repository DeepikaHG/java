import java.io.FileOutputStream;

public class Creatingfile2 { //used for binary files and also txt files
    public static void main(String[] args) {
        String s="four.png"; //we can use this also otherwise we can put directly pathname
        try (FileOutputStream obj = new FileOutputStream(s)) {
            System.out.println("File created successfully");
        } catch (Exception e) {
            System.out.println("Failed to create the file");
        }
    }
}

