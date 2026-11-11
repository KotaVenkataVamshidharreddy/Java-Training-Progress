// Q1: Parse Integer Safely practice for try-catch.
public class ParseIntegerSafely {
    public static void main(String[] args) {
        try {
            System.out.println(Integer.parseInt("42"));
        }
        catch (NumberFormatException e) {
            System.out.println("Not an integer");
        }
    }
}
