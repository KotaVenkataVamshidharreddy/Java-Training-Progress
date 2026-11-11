public class PriorityQueueDemo {
    public static void main(String[] args) {
        java.util.Queue<Integer> queue = new java.util.PriorityQueue<>();
        queue.add(8);
        queue.add(2);
        queue.add(5);

        while (!queue.isEmpty()) {
            System.out.print(queue.remove() + " ");
        }
        System.out.println();
    }
}
