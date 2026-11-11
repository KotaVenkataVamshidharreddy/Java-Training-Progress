// Q1: Practise Trace Loop.
public class TraceLoop {
    static int factorial(int n) {
        return n<=1?1:n * factorial(n-1);
    }
    public static void main(String[] args) {
        int total = 0;
        for (int i = 1; i<=5; i ++ ) {
            total+=i;
            System.out.println("i=" + i + ", total=" + total);
        }
    }
}
