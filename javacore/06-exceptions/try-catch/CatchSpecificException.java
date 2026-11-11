// Q6: Catch Specific Exception practice for try-catch.
public class CatchSpecificException {
    public static void main(String[] args) {
        try {
            java.util.Objects.requireNonNull(null, "name is required");
        }
        catch (NullPointerException e) {
            System.out.println(e.getMessage());
        }
    }
}
