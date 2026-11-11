// Practice 3: Retry Counter: RetryCounter a small example for do-while practice.
public class RetryCounter {
    public static void main(String[] args) {
        int limit = 8; int result = 0; for (int n = 1; n <= limit; n++) { if (n % 2 == 0) result += n; } System.out.println("Even-number total up to " + limit + " = " + result);
    }
}
