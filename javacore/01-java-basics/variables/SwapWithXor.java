// Q9: Swap two integer variables using XOR assignment.
public class SwapWithXor {
    public static void main(String[] args) {
        int first = 14, second = 29;
        first ^= second;
        second ^= first;
        first ^= second;
        System.out.println("first=" + first + ", second=" + second);
    }
}
