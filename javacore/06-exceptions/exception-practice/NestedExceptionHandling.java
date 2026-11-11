// Q5: Nested Exception Handling practice for exception-practice.
public class NestedExceptionHandling {
    public static void main(String[] args) {
        try {
            try {
                throw new IllegalArgumentException("inner");
            }
            catch (IllegalArgumentException e) {
                throw new IllegalStateException("outer", e);
            }
        }
        catch (IllegalStateException e) {
            System.out.println(e.getCause().getMessage());
        }
    }
}
