// Q3: Practise Deque Demo in queue.
public class DequeDemo {
    public static void main(String[] args) {
        java.util.Deque<String> d = new java.util.ArrayDeque<>();
        d.addFirst("front");
        d.addLast("back");
        System.out.println(d);
    }
}
