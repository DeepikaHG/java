import java.util.ArrayDeque;

public class Arraydeque1 {
    public static void main(String[] args) {
        ArrayDeque<Integer> numbers=new ArrayDeque<>();
        numbers.offer(5);
        numbers.offer(6);
        numbers.offer(4);
        numbers.offer(2);

        System.out.println(numbers);
        System.out.println(numbers.poll());
        System.out.println(numbers);
        System.out.println(numbers.peek());
        numbers.push(10);
        System.out.println(numbers);
        numbers.pop();
        System.out.println(numbers);
        numbers.addFirst(20);
        System.out.println(numbers);
        numbers.addLast(30);
        System.out.println(numbers);
        System.out.println(numbers.size());
        numbers.add(40);
        System.out.println(numbers);
    }
}
