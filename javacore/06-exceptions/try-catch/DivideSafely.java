// Q2: Divide Safely practice for try-catch.
public class DivideSafely {
    public static void main(String[] args) {
        try {
            int divisor = 0;
            System.out.println(100 / divisor);
        }
        catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        }
    }
}
