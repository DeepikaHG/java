import java.util.TreeSet; //ascending order

public class SetInterface2 {
    public static void main(String[] args) {
        TreeSet<Integer> n=new TreeSet<>();
        n.add(50);
        n.add(1);
        n.add(6);
        n.add(8);
        System.out.println(n);
        n.remove(50);
        System.out.println(n);
        System.out.println(n.first()); //read the smallest  element in tree
        System.out.println(n.last()); //read the largest element
        System.out.println(n);
        System.out.println(n.ceiling(2)); //elements greater than or equal to 2 and it print any one only
        System.out.println(n.floor(2)); // elements less than or equal to 2
        System.out.println(n);
        System.out.println(n.higher(3)); //greater than
        System.out.println(n.lower(3)); //lower than
    }
}
