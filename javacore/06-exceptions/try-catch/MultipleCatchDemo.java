// Q4: Multiple Catch Demo practice for try-catch.
public class MultipleCatchDemo {
    public static void main(String[] args) {
        try {
            Integer.parseInt("x");
        }
        catch (NumberFormatException e) {
            System.out.println("Bad number");
        }
        catch (RuntimeException e) {
            System.out.println("Other runtime problem");
        }
    }
}
