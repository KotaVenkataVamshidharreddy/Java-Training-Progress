// Q1: Safe Division practice for exception-practice.
public class SafeDivision {
    public static void main(String[] args) {
        try {
            System.out.println(24 / 0);
        }
        catch (ArithmeticException e) {
            System.out.println("Use a nonzero divisor");
        }
    }
}
