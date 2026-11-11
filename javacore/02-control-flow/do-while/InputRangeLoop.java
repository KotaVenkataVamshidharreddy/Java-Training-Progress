// Practice 5: Input Range Loop: InputRangeLoop a small example for do-while practice.
public class InputRangeLoop {
    public static void main(String[] args) {
        int limit = 10; int result = 0; for (int n = 1; n <= limit; n++) { if (n % 2 == 0) result += n; } System.out.println("Even-number total up to " + limit + " = " + result);
    }
}
