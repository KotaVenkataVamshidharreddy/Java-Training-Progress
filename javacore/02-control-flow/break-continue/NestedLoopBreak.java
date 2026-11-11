// Practice 5: Nested Loop Break: NestedLoopBreak a small example for break-continue practice.
public class NestedLoopBreak {
    public static void main(String[] args) {
        int limit = 10; int result = 0; for (int n = 1; n <= limit; n++) { if (n % 2 == 0) result += n; } System.out.println("Even-number total up to " + limit + " = " + result);
    }
}
