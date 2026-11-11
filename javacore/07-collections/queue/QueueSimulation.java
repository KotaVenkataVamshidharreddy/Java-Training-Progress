// Q5: Practise Queue Simulation in queue.
public class QueueSimulation {
    public static void main(String[] args) {
        java.util.Queue<String> q = new java.util.ArrayDeque<>(java.util.List.of("A", "B", "C"));
        String served = q.poll();
        q.offer("D");
        System.out.println(served + " -> " + q);
    }
}
