import java.util.LinkedList;

public class Listinterface2 {
    public static void main(String[] args) {
        LinkedList<String> cars=new LinkedList<>();
        cars.add("benz");
        cars.add("bnw");
        cars.add("swift");
        cars.add(1,"Safari");
        System.out.println(cars);
        cars.addFirst("bollero");
        System.out.println(cars);
        cars.addLast("kia");
        System.out.println(cars);
        cars.indexOf("benz"); // for fetching element and linked list is not supported
        System.out.println(cars);
        System.out.println(cars.peek()); //for header method or fetch the first element
        System.out.println(cars);
        System.out.println(cars.poll()); //for remove the first method
        System.out.println(cars);
        cars.offer("creta"); //add the element for last
        System.out.println(cars);

    }
}
