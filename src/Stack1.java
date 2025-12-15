import java.util.Stack;

public class Stack1 {
    public static void main(String[] args) {
        Stack<Integer> number=new Stack<>();
        number.push(2);
        number.push(1);
        number.push(5);
        System.out.println(number);
        number.pop();
        System.out.println(number);
        number.isEmpty();
        System.out.println(number.isEmpty());
        System.out.println(number.capacity());
        System.out.println(number.iterator()); // same as loops it fetch one one method at a time


    }
}
