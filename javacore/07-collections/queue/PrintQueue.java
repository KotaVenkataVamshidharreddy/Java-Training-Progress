// Q1: Practise Print Queue in queue.
public class PrintQueue {
    public static void main(String[] args) {
        java.util.Queue<String> q = new java.util.ArrayDeque<>();
        q.add("Report");
        q.add("Invoice");
        System.out.println(q.remove());
    }
}
