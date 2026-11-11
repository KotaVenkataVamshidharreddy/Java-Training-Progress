public class FibonacciMethod {
    static int fibonacci(int position) {
        if (position < 0) {
            throw new IllegalArgumentException("Position must not be negative.");
        }
        if (position < 2) {
            return position;
        }

        int previous = 0;
        int current = 1;
        for (int index = 2; index <= position; index ++ ) {
            int next = previous + current;
            previous = current;
            current = next;
        }
        return current;
    }

    public static void main(String[] args) {
        System.out.println(fibonacci(8));
    }
}
