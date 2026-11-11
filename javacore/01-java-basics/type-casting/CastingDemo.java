// Q1: Show widening and narrowing conversions.
public class CastingDemo {
    public static void main(String[] args) {
        int whole = 42;
        double widened = whole;
        double price = 19.99;
        int truncated = (int) price;
        System.out.println("Widened: " + widened + ", narrowed: " + truncated);
    }
}
