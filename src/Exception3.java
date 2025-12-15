public class Exception3 {
    public static void main(String[] args) {
        try{
            String name=null;
            System.out.println(name);
        }
        catch(Exception e){
            System.out.println(e);
        }
        finally {
            System.out.println("mandatory");
        }
    }
}
