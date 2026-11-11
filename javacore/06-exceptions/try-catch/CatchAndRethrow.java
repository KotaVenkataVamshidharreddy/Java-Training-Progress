// Q8: Catch And Rethrow practice for try-catch.
public class CatchAndRethrow {
    public static void main(String[] args) {
        try {
            throw new IllegalArgumentException("invalid value");
        }
        catch (IllegalArgumentException e) {
            throw new IllegalStateException("validation failed", e);
        }
    }
}
