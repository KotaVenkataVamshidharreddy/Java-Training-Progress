// Q2: Print the first n Fibonacci numbers using recursion.
public class Fibonacci {
    static int fibonacci(int n) {
        return n < 2 ? n : fibonacci(n - 1) + fibonacci(n - 2);
    }
    public static void main(String[] args) {
        int count = 8;
        for (int i = 0; i < count; i ++ ) {
            {
                System.out.print(fibonacci(i) + " ");
            }
        }
    }
}
