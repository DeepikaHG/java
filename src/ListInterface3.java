import java.util.Vector;

public class ListInterface3 {
    public static void main(String[] args) {
        Vector<Integer> rollno=new Vector<>();
        rollno.add(01);
        rollno.add(02);
        rollno.add(03);
        System.out.println(rollno);
        rollno.add(1,5);
        System.out.println(rollno);
        rollno.remove(2);
        System.out.println(rollno);
        System.out.println(rollno.size());
        System.out.println(rollno.get(1));
        System.out.println(rollno.set(1,5));
        System.out.println(rollno);
        System.out.println(rollno.contains(5));
        System.out.println(rollno.isEmpty());
        System.out.println(rollno);
        rollno.remove(2);
        System.out.println(rollno);
        rollno.addFirst(9);
        System.out.println(rollno);
        rollno.addLast(0);
        System.out.println(rollno);
        rollno.clear();
        System.out.println(rollno);
    }
}
