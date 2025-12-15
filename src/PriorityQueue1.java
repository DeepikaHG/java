import java.util.PriorityQueue;

public class PriorityQueue1 {
    public static void main(String[] args) {
        PriorityQueue<Integer> numbers=new PriorityQueue();
        numbers.offer(5); //for insert the method
        numbers.offer(6);
        numbers.offer(4);
        numbers.offer(2);

        System.out.println(numbers);
        System.out.println(numbers.poll()); //for delete the method
        System.out.println(numbers.peek()); //for delete from the first
    }
}
