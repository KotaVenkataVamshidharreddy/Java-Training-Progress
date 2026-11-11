// Practice 4: Stop At Zero: StopAtZero a small example for break-continue practice.
public class StopAtZero {
    public static void main(String[] args) {
        int limit = 9; int result = 0; for (int n = 1; n <= limit; n++) { if (n % 2 == 0) result += n; } System.out.println("Even-number total up to " + limit + " = " + result);
    }
}
