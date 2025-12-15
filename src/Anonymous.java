abstract class demo6 { //imp question
    abstract void add(int a, int b);
}
public class Anonymous {
    public static void main(String[] args) {
        demo6 obj = new demo6() {
            public void add(int a, int b) {
                System.out.println(a + b);
            }
        };
        obj.add(5,8);
    }
}
