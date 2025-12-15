import java.util.HashSet; //random order

public class Setinterface1 {
    public static void main(String[] args) {
        HashSet<Integer> n=new HashSet<>();
        n.add(50);
        n.add(1);
        n.add(6);
        n.add(8);
        System.out.println(n);
        n.remove(50);
        System.out.println(n);
        System.out.println(n.contains(14));
        n.iterator();
        System.out.println(n);
        n.clear();
        System.out.println(n);
        System.out.println(n.isEmpty());
    }
}
