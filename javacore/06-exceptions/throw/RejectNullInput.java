// Q5: Reject Null Input practice for throw.
public class RejectNullInput {
    public static void main(String[] args) {
        String name = null;
        if (name == null) throw new IllegalArgumentException("Name cannot be null");
    }
}
