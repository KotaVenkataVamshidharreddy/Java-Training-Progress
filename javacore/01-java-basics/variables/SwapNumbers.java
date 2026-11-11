// Q2: Swap two values first with a temporary variable, then with arithmetic.
public class SwapNumbers {
    public static void main(String[] args) {
        int a = 12, b = 35;
        int temp = a; a = b; b = temp;
        System.out.println("Using temp: a=" + a + ", b=" + b);
        a = 12; b = 35;
        a = a + b; b = a - b; a = a - b;
        System.out.println("Without temp: a=" + a + ", b=" + b);
    }
}
