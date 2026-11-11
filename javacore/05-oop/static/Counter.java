// Q1: Use a static field to count created objects.
public class Counter {
    static int created = 0;
    Counter() {
        created ++ ;
    }
    public static void main(String[] args) {
        new Counter();
        new Counter();
        new Counter();
        System.out.println(created);
    }
}
