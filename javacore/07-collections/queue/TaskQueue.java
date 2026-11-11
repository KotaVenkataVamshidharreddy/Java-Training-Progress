public class TaskQueue {
    public static void main(String[] args) {
        java.util.Queue<Integer> tasks = new java.util.ArrayDeque<>();
        tasks.add(101);
        tasks.add(102);
        tasks.add(103);

        while (!tasks.isEmpty()) {
            int task = tasks.remove();
            System.out.println("Processing task " + task);
        }
    }
}
