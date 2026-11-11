// Q1: Calculate factorial recursively.
public class Factorial {
    static long factorial(int n) {
        if (n < 0) throw new IllegalArgumentException("n must be non-negative");
        return n <= 1 ? 1 : n * factorial(n - 1);
    }
    public static void main(String[] args) {
        System.out.println(factorial(5));
    }
}
